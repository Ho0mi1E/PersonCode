package com.example.my_lifecoding.data.api

import com.example.my_lifecoding.data.model.PersonDTO
import retrofit2.http.GET

interface ApiService {

    @GET("users")
    suspend fun getPerson(): List<PersonDTO>
}