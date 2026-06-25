package com.example.peoplecounter.ui.counter

sealed class CounterEvent {
    data object Increment : CounterEvent()
    data object Decrement : CounterEvent()
    data object Clear : CounterEvent()
    data class SaveCount(val name: String) : CounterEvent()
    data object OnHistoryClick : CounterEvent()
}