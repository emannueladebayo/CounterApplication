package com.example.peoplecounter.ui.add_edit_count

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.peoplecounter.data.Count
import com.example.peoplecounter.data.CountRepository
import com.example.peoplecounter.util.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditCountViewModel @Inject constructor(
    private val repository: CountRepository,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val _countName = mutableStateOf("")
    val countName: State<String> = _countName

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    private var currentCountId: Int? = null
    private var currentCountValue: Int = 0

    init {
        savedStateHandle.get<Int>("countId")?.let { countId ->
            if(countId != -1) {
                viewModelScope.launch {
                    repository.getCountById(countId)?.let { count ->
                        _countName.value = count.name
                        currentCountId = count.id
                        currentCountValue = count.value
                    }
                }
            }
        }
    }

    fun onEvent(event: AddEditCountEvent) {
        when(event) {
            is AddEditCountEvent.EnteredName -> {
                _countName.value = event.value
            }
            is AddEditCountEvent.SaveCount -> {
                viewModelScope.launch {
                    if(_countName.value.isBlank()) {
                        _uiEvent.send(UiEvent.ShowSnackbar(message = "Name cannot be empty"))
                        return@launch
                    }
                    repository.insertCount(
                        Count(
                            name = _countName.value,
                            value = currentCountValue,
                            timestamp = System.currentTimeMillis(),
                            id = currentCountId
                        )
                    )
                    _uiEvent.send(UiEvent.PopBackStack)
                }
            }
        }
    }
}