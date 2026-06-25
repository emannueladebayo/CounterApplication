package com.example.peoplecounter.ui.history

import com.example.peoplecounter.data.Count

sealed class HistoryEvent {
    data class DeleteCount(val count: Count) : HistoryEvent()
    data class UpdateCountName(val count: Count, val newName: String) : HistoryEvent()
}