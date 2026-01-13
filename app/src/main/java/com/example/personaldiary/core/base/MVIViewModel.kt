package com.example.personaldiary.core.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Базовый абстрактный MVI ViewModel
 * @param State - тип состояния UI
 * @param Intent - тип действий пользователя
 * @param initialState - начальное состояние
 */
abstract class MVIViewModel <State, Intent> (initialState: State) : ViewModel() {
    private val _state = MutableStateFlow<State>(initialState)
    val state: StateFlow<State> = _state.asStateFlow()

    fun sendIntent(intent: Intent) {
        viewModelScope.launch(Dispatchers.IO) {
            handleIntent(intent)
        }
    }

    protected abstract suspend fun handleIntent(intent: Intent)

    protected fun updateState(reducer: State.() -> State) {
        _state.value = _state.value.reducer()
    }

}