package com.example.mvvmdemo.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.mvvmdemo.data.local.database.model.TodoEntity

@Database(
    entities = [TodoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun todoDao(): TodoDao
}