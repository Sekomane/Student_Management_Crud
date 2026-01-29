package com.technon.simplecrud

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class StudentViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var repository: InMemoryStudentRepository
    private lateinit var viewModel: StudentViewModel

    @Before
    fun setup() {
        repository = InMemoryStudentRepository()
        viewModel = StudentViewModel(repository)
    }

    @Test
    fun addStudent_success() = runTest {
        viewModel.addStudent(1, "John")

        val result = viewModel.result.getOrAwaitValue()
        assertEquals("Student Added", result)
    }

    @Test
    fun addStudent_duplicateId() = runTest {
        viewModel.addStudent(1, "John")
        viewModel.addStudent(1, "Mike")

        val result = viewModel.result.getOrAwaitValue()
        assertEquals("Student already exists", result)
    }

    @Test
    fun addStudent_invalidInput() = runTest {
        viewModel.addStudent(null, "")

        val result = viewModel.result.getOrAwaitValue()
        assertEquals("Invalid input", result)
    }

    @Test
    fun searchStudent_found() = runTest {
        viewModel.addStudent(2, "Alice")
        viewModel.searchStudent(2)

        val result = viewModel.result.getOrAwaitValue()
        assertEquals("ID: 2, Name: Alice", result)
    }

    @Test
    fun searchStudent_notFound() = runTest {
        viewModel.searchStudent(99)

        val result = viewModel.result.getOrAwaitValue()
        assertEquals("Student not found", result)
    }
}
