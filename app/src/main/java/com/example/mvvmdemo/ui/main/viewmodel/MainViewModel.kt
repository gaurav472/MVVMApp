package com.example.mvvmdemo.ui.main.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmdemo.data.repository.TodoRepository
import com.example.mvvmdemo.uistate.ResultState
import com.example.mvvmdemo.uistate.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: TodoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        observeTodos()
        fetchTodosIfNeeded()
    }

    private fun observeTodos() {
        viewModelScope.launch {
            repository.observeTodos()
                .collect { result ->

                    _uiState.value = when (result) {

                        is ResultState.Success -> {
                            UiState.Success(result.data)
                        }

                        is ResultState.Error -> {
                            UiState.Error(result.message)
                        }

                        is ResultState.Loading -> {
                            UiState.Loading
                        }
                    }
                }
        }
    }

    private fun fetchTodosIfNeeded() {
        viewModelScope.launch {
            try {
                if (repository.shouldFetchData()) {
                    refreshTodos()
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Failed to fetch todos")
            }
        }
    }

    fun refreshTodos() {
        viewModelScope.launch {

            _uiState.value = UiState.Loading

            when (val result = repository.refreshTodos()) {

                is ResultState.Success -> {
                    // DB observer will automatically update UI
                }

                is ResultState.Error -> {
                    _uiState.value = UiState.Error(result.message)
                }

                is ResultState.Loading -> {
                    _uiState.value = UiState.Loading
                }
            }
        }
    }
}