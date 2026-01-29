package com.technon.simplecrud

class InMemoryStudentRepository : StudentRepository {

    private val students = mutableListOf<Student>()

    override suspend fun addStudent(student: Student) {
        if (students.any { it.id == student.id }) {
            throw IllegalStateException("Duplicate ID")
        }
        students.add(student)
    }

    override suspend fun updateStudent(id: Int, name: String) {
        val index = students.indexOfFirst { it.id == id }
        if (index != -1) {
            students[index] = students[index].copy(name = name)
        }
    }

    override suspend fun deleteStudent(id: Int) {
        students.removeIf { it.id == id }
    }

    override suspend fun getStudentById(id: Int): Student? {
        return students.find { it.id == id }
    }

    override suspend fun getAllStudents(): List<Student> {
        return students.toList()
    }
}
