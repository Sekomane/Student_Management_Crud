package com.technon.simplecrud

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class StudentViewModel(
    private val repository: StudentRepository
) : ViewModel() {

    private val _result = MutableLiveData<String>()
    val result: LiveData<String> = _result

    fun addStudent(id: Int?, name: String?) {
        viewModelScope.launch {
            if (id == null || id <= 0 || name.isNullOrBlank()) {
                _result.postValue("Invalid input")
                return@launch
            }

            try {
                repository.addStudent(Student(id, name.trim()))
                _result.postValue("Student Added")
            } catch (e: Exception) {
                _result.postValue("Student already exists")
            }
        }
    }

    fun updateStudent(id: Int?, name: String?) {
        viewModelScope.launch {
            if (id == null || name.isNullOrBlank()) {
                _result.postValue("Invalid input")
                return@launch
            }

            repository.updateStudent(id, name.trim())
            _result.postValue("Student updated")
        }
    }

    fun deleteStudent(id: Int?) {
        viewModelScope.launch {
            if (id == null) {
                _result.postValue("Invalid ID")
                return@launch
            }

            repository.deleteStudent(id)
            _result.postValue("Student deleted")
        }
    }

    fun searchStudent(id: Int?) {
        viewModelScope.launch {
            if (id == null) {
                _result.postValue("Invalid ID")
                return@launch
            }

            val student = repository.getStudentById(id)
            _result.postValue(
                student?.let {
                    "ID: ${it.id}, Name: ${it.name}"
                } ?: "Student not found"
            )
        }
    }

    fun viewAllStudents() {
        viewModelScope.launch {
            val students = repository.getAllStudents()
            _result.postValue(
                if (students.isEmpty()) {
                    "No students available"
                } else {
                    students.joinToString("\n") {
                        "ID: ${it.id}, Name: ${it.name}"
                    }
                }
            )
        }
    }
}
