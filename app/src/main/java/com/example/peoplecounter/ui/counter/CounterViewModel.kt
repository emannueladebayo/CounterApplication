package com.example.peoplecounter.ui.counter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.peoplecounter.data.Count
import com.example.peoplecounter.data.CountRepository
import com.example.peoplecounter.util.Routes
import com.example.peoplecounter.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CounterViewModel @Inject constructor(
    private val repository: CountRepository
) : ViewModel() {

    private val _count = MutableStateFlow(0)
    val count = _count.asStateFlow()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    fun onEvent(event: CounterEvent) {
        when (event) {
            is CounterEvent.Increment -> incrementCount()
            is CounterEvent.Decrement -> decrementCount()
            is CounterEvent.Clear -> clearCount()
            is CounterEvent.SaveCount -> saveCountToDatabase(event.name)
            is CounterEvent.OnHistoryClick -> sendUiEvent(UiEvent.Navigate(Routes.HISTORY))
        }
    }

    private fun incrementCount() {
        _count.value += 1
    }

    private fun decrementCount() {
        if (_count.value > 0) {
            _count.value -= 1
        }
    }

    private fun clearCount() {
        _count.value = 0
    }

    private fun saveCountToDatabase(name: String) {
        viewModelScope.launch {
            if (name.isBlank()) {
                _uiEvent.send(UiEvent.ShowSnackbar("Please enter a name"))
                return@launch
            }
            repository.insertCount(
                Count(
                    name = name,
                    value = _count.value,
                    timestamp = System.currentTimeMillis()
                )
            )
            clearCount()
            _uiEvent.send(UiEvent.ShowSnackbar("Count saved successfully"))
        }
    }

    private fun sendUiEvent(event: UiEvent) {
        viewModelScope.launch {
            _uiEvent.send(event)
        }
    }
}