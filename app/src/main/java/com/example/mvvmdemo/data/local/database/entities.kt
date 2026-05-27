package com.example.mvvmdemo.data.local.database

import com.example.mvvmdemo.data.local.database.model.TodoEntity
import com.example.mvvmdemo.data.remote.model.TodoDto

fun TodoDto.toEntity(): TodoEntity {

    return TodoEntity(
        id = id,
        todo = todo,
        completed = completed
    )
}