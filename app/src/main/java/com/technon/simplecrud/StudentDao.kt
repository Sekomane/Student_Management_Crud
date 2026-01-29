package com.technon.simplecrud

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface StudentDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(student: Student)

    @Query("SELECT * FROM students")
    suspend fun getAllStudents(): List<Student>

    @Query("SELECT * FROM students WHERE id = :id")
    suspend fun getStudentById(id: Int): Student?

    @Query("UPDATE students SET name = :name WHERE id = :id")
    suspend fun updateStudent(id: Int, name: String)

    @Query("DELETE FROM students WHERE id = :id")
    suspend fun deleteStudent(id: Int)
}
