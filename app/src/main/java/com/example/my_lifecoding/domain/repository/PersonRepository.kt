package com.example.my_lifecoding.domain.repository

import com.example.my_lifecoding.data.model.PersonDTO

interface PersonRepository {

    suspend fun getPersonDTO() : List<PersonDTO>
}