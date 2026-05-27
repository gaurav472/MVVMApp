package com.example.mvvmdemo.data.repository

import com.example.mvvmdemo.data.local.database.TodoDao
import com.example.mvvmdemo.data.local.database.model.TodoEntity
import com.example.mvvmdemo.data.local.database.toEntity
import com.example.mvvmdemo.data.remote.ApiService
import com.example.mvvmdemo.uistate.ResultState
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class TodoRepository @Inject constructor(
    private val apiService: ApiService,
    private val todoDao: TodoDao
) {

    /**
     * Single source of truth from DB
     */
    fun observeTodos(): Flow<ResultState<List<TodoEntity>>> {
        return todoDao.getTodos()
            .map { entities ->
                ResultState.Success(entities.sortedBy { it.id }) as ResultState<List<TodoEntity>>
            }
            .catch { e ->
                emit(ResultState.Error(e.message ?: "Unknown error"))
            }
    }
    /**
     * Simple cache check
     */
    suspend fun shouldFetchData(): Boolean {
        return todoDao.getTodoCount() == 0
    }

    /**
     * Refresh from API and replace local DB
     */
    suspend fun refreshTodos(): ResultState<Unit> {
        return try {

            val response = apiService.getTodos()
            val entities = response.todos.map { it.toEntity() }

            withContext(Dispatchers.IO) {
                todoDao.replaceTodos(entities)
            }

            ResultState.Success(Unit)

        } catch (e: Exception) {
            ResultState.Error(e.message ?: "Failed to refresh todos")
        }
    }
}