package com.example.my_lifecoding.domain.mapper

import com.example.my_lifecoding.data.model.PersonDTO
import com.example.my_lifecoding.domain.model.Person

fun PersonDTO.toPerson() : Person{
    return Person(
        createdAt,
        name,
        avatar,
        id
    )
}