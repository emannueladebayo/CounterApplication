package com.example.peoplecounter.ui.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.peoplecounter.data.CountRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val repository: CountRepository
) : ViewModel() {

    val counts = repository.getCounts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun onEvent(event: HistoryEvent) {
        when (event) {
            is HistoryEvent.DeleteCount -> deleteCount(event)
            is HistoryEvent.UpdateCountName -> updateCountName(event)
        }
    }

    private fun deleteCount(event: HistoryEvent.DeleteCount) {
        viewModelScope.launch {
            repository.deleteCount(event.count)
        }
    }

    private fun updateCountName(event: HistoryEvent.UpdateCountName) {
        viewModelScope.launch {
            if (event.newName.isNotBlank()) {
                repository.insertCount(event.count.copy(name = event.newName))
            }
        }
    }
}