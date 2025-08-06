package com.example.my_lifecoding.domain.useCase

import com.example.my_lifecoding.domain.mapper.toPerson
import com.example.my_lifecoding.domain.model.Person
import com.example.my_lifecoding.domain.repository.PersonRepository
import javax.inject.Inject

class GetPersonUseCase @Inject constructor(
    private val repository: PersonRepository
) {
    suspend operator fun invoke() : List<Person>{
        return repository.getPersonDTO().map { it.toPerson() }
    }
}