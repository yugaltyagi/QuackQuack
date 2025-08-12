package com.example.quackquack

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Headers

interface DadJokeService {
    @Headers("Accept: application/json")
    @GET("/")
    fun getRandomQuote(): Call<DadJoke>
}
