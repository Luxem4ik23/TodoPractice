package com.example.todopractice.domain.usecase

import com.example.todopractice.domain.repository.TodoRepository

class ToggleTodoUseCase(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(id: Int) {
        repository.toggleTodo(id)
    }
}