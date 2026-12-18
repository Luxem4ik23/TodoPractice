package com.example.todopractice.data.repository

import com.example.todopractice.data.local.TodoJsonDataSource
import com.example.todopractice.domain.model.TodoItem
import com.example.todopractice.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private var cache: MutableList<TodoItem>? = null

    private fun items(): MutableList<TodoItem> {
        if (cache == null) {
            cache = dataSource.getTodos()
                .map { dto ->
                    TodoItem(
                        id = dto.id,
                        title = dto.title,
                        description = dto.description,
                        isCompleted = dto.isCompleted
                    )
                }
                .toMutableList()
        }
        return cache!!
    }

    override suspend fun getTodos(): List<TodoItem> {
        return items().toList()
    }

    override suspend fun toggleTodo(id: Int) {
        val list = items()
        val index = list.indexOfFirst { it.id == id }

        if (index >= 0) {
            list[index] = list[index].copy(
                isCompleted = !list[index].isCompleted
            )
        }
    }
}