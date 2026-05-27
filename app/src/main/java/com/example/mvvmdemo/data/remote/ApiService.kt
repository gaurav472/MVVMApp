package com.example.mvvmdemo.data.remote

import com.example.mvvmdemo.data.remote.model.TodoResponse
import retrofit2.http.GET

interface ApiService {

    @GET("todos")
    suspend fun getTodos(): TodoResponse
}
