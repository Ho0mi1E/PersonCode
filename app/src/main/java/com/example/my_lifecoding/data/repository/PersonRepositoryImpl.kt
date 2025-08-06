package com.example.my_lifecoding.data.repository

import com.example.my_lifecoding.data.api.ApiService
import com.example.my_lifecoding.data.model.PersonDTO
import com.example.my_lifecoding.domain.repository.PersonRepository
import kotlinx.coroutines.delay
import javax.inject.Inject

class PersonRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : PersonRepository {
    override suspend fun getPersonDTO(): List<PersonDTO> {
        return apiService.getPerson()
    }
}