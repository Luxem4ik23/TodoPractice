package com.example.todopractice

import com.example.todopractice.domain.model.TodoItem
import com.example.todopractice.domain.repository.TodoRepository
import com.example.todopractice.domain.usecase.GetTodosUseCase
import com.example.todopractice.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TodoUseCaseTest {

    @Test
    fun getTodosUseCaseReturnsThreeTasks() = runBlocking {
        val useCase = GetTodosUseCase(FakeTodoRepository())

        val result = useCase()

        assertEquals(3, result.size)
    }

    @Test
    fun toggleTodoChangesIsCompleted() = runBlocking {
        val repository = FakeTodoRepository()
        val useCase = ToggleTodoUseCase(repository)

        useCase(1)

        val changedTodo = repository.getTodos().first { it.id == 1 }
        assertTrue(changedTodo.isCompleted)
    }
}

private class FakeTodoRepository : TodoRepository {
    private val items = mutableListOf(
        TodoItem(1, "Купить молоко", "2 литра", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ", "Android", false)
    )

    override suspend fun getTodos(): List<TodoItem> = items.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = items.indexOfFirst { it.id == id }
        if (index >= 0) {
            items[index] = items[index].copy(
                isCompleted = !items[index].isCompleted
            )
        }
    }
}