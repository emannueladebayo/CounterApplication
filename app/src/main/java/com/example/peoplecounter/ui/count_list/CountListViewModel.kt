package com.example.peoplecounter.ui.count_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.peoplecounter.data.CountRepository
import com.example.peoplecounter.util.Routes
import com.example.peoplecounter.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CountListViewModel @Inject constructor(
    private val repository: CountRepository
): ViewModel() {

    val counts = repository.getCounts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    fun onEvent(event: CountListEvent) {
        when(event) {
            is CountListEvent.DeleteCount -> {
                viewModelScope.launch {
                    repository.deleteCount(event.count)
                }
            }
            is CountListEvent.IncrementCount -> {
                viewModelScope.launch {
                    repository.insertCount(event.count.copy(value = event.count.value + 1))
                }
            }
            is CountListEvent.DecrementCount -> {
                viewModelScope.launch {
                    if(event.count.value > 0) {
                        repository.insertCount(event.count.copy(value = event.count.value - 1))
                    }
                }
            }
            is CountListEvent.OnAddCountClick -> {
                sendUiEvent(UiEvent.Navigate(Routes.ADD_EDIT_COUNT))
            }
        }
    }

    private fun sendUiEvent(event: UiEvent) {
        viewModelScope.launch {
            _uiEvent.send(event)
        }
    }
}