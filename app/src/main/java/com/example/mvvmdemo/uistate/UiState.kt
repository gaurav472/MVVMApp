package com.example.mvvmdemo.uistate

import com.example.mvvmdemo.data.local.database.model.TodoEntity

sealed interface UiState {

    data object Loading : UiState

    data class Success(
        val data: List<TodoEntity>
    ) : UiState

    data class Error(
        val message: String
    ) : UiState
}