package com.example.my_lifecoding.presintation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.my_lifecoding.domain.model.Person
import com.example.my_lifecoding.domain.useCase.GetPersonUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class PersonViewModel @Inject constructor(
    private val getPersonUseCase: GetPersonUseCase
) : ViewModel() {

    private val _persons = MutableStateFlow<List<Person>>(emptyList())
     val persons = _persons.asStateFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
        _persons.value = getPersonUseCase()
        }
    }
}