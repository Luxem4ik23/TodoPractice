package com.example.todopractice.domain.usecase

import com.example.todopractice.domain.model.TodoItem
import com.example.todopractice.domain.repository.TodoRepository

class GetTodosUseCase(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(): List<TodoItem> {
        return repository.getTodos()
    }
}