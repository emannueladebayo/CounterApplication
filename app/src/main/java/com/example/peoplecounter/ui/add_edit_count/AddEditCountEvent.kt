package com.example.peoplecounter.ui.add_edit_count

sealed class AddEditCountEvent {
    data class EnteredName(val value: String): AddEditCountEvent()
    data object SaveCount: AddEditCountEvent()
}