package com.example.mvvmdemo.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.mvvmdemo.data.local.database.model.TodoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {

    // Always keep UI stable ordering
    @Query("SELECT * FROM todos ORDER BY id ASC")
    fun getTodos(): Flow<List<TodoEntity>>

    // Replace existing rows safely
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTodos(todos: List<TodoEntity>)

    @Query("SELECT COUNT(*) FROM todos")
    suspend fun getTodoCount(): Int

    @Query("DELETE FROM todos")
    suspend fun clearTodos()

    // 🔥 IMPORTANT: Atomic refresh operation (fixes swipe + partial update bugs)
    @Transaction
    suspend fun replaceTodos(todos: List<TodoEntity>) {
        clearTodos()
        insertTodos(todos)
    }
}