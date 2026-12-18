package com.example.todopractice.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.todopractice.domain.model.TodoItem
import com.example.todopractice.domain.repository.TodoRepository
import com.example.todopractice.domain.usecase.GetTodosUseCase
import com.example.todopractice.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TodoViewModel(
    repository: TodoRepository
) : ViewModel() {
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())
    val todos = _todos.asStateFlow()

    init {
        viewModelScope.launch {
            _todos.value = getTodos()
        }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            toggleTodo(id)
            _todos.value = getTodos()
        }
    }

    class Factory(
        private val repository: TodoRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {
                return TodoViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}