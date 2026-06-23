package com.example.peoplecounter.ui.count_list

import com.example.peoplecounter.data.Count

sealed class CountListEvent {
    data class DeleteCount(val count: Count): CountListEvent()
    data class IncrementCount(val count: Count): CountListEvent()
    data class DecrementCount(val count: Count): CountListEvent()
    data object OnAddCountClick: CountListEvent()
}