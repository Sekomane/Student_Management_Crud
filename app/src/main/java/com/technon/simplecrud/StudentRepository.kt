package com.technon.simplecrud

interface StudentRepository {

    suspend fun addStudent(student: Student)

    suspend fun updateStudent(id: Int, name: String)

    suspend fun deleteStudent(id: Int)

    suspend fun getStudentById(id: Int): Student?

    suspend fun getAllStudents(): List<Student>
}
