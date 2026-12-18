package com.example.todopractice.presentation.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.todopractice.R
import com.example.todopractice.domain.model.TodoItem

@Composable
fun TodoListScreen(
    todos: List<TodoItem>,
    modifier: Modifier = Modifier,
    onOpen: (Int) -> Unit,
    onToggle: (Int) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("todo_list"),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(todos, key = { it.id }) { todo ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpen(todo.id) }
                        .testTag("todo_card_${todo.id}")
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_task),
                        contentDescription = todo.title,
                        modifier = Modifier.size(64.dp)
                    )

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp)
                    ) {
                        Text(
                            text = todo.title,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            text = todo.description,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    Checkbox(
                        checked = todo.isCompleted,
                        onCheckedChange = { onToggle(todo.id) },
                        modifier = Modifier.testTag("todo_checkbox_${todo.id}")
                    )
                }
            }
        }
    }
}

@Composable
fun TodoDetailScreen(
    todo: TodoItem,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("Назад")
        }

        Text("Детали задачи", style = MaterialTheme.typography.titleLarge)
        Text(todo.title)
        Text(todo.description)
        Text(
            if (todo.isCompleted) "Статус: выполнена"
            else "Статус: не выполнена"
        )
    }
}