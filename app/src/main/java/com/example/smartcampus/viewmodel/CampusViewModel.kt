package com.example.smartcampus

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.smartcampus.model.Facility
import com.example.smartcampus.model.Person
import com.example.smartcampus.model.Role

class CampusViewModel {

    var people by mutableStateOf(
        listOf(
            Person(1, "Aruzhan", Role.STUDENT),
            Person(2, "Dias", Role.LECTURER),
            Person(3, "Madina", Role.STAFF)
        )
    )
        private set

    val facilities = listOf(
        Facility(1, "Library"),
        Facility(2, "Lab 101"),
        Facility(3, "Main Building")
    )

    fun getPerson(id: Int): Person? = people.find { it.id == id }

    fun toggleAccess(personId: Int, facility: Facility) {
        people = people.map { person ->
            if (person.id == personId) {
                val updated = person.access.toMutableList()
                if (updated.contains(facility)) updated.remove(facility)
                else updated.add(facility)
                person.copy(access = updated)
            } else person
        }
    }
}