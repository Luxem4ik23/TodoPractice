package com.example.todopractice.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todopractice.domain.model.TodoItem
import com.example.todopractice.presentation.ui.screen.CounterScreen
import com.example.todopractice.presentation.ui.screen.TodoDetailScreen
import com.example.todopractice.presentation.ui.screen.TodoListScreen
import com.example.todopractice.presentation.viewmodel.CounterViewModel
import com.example.todopractice.presentation.viewmodel.TodoViewModel

@Composable
fun AppNavigation(
    counterViewModel: CounterViewModel,
    todoViewModel: TodoViewModel,
    widthSizeClass: WindowWidthSizeClass
) {
    val navController = rememberNavController()
    val todos by todoViewModel.todos.collectAsState()
    val wide = widthSizeClass != WindowWidthSizeClass.Compact

    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("home") {
            TodoPage(
                todos = todos,
                selectedTodo = null,
                showDetail = false,
                wide = wide,
                onOpen = { id -> navController.navigate("details/$id") },
                onToggle = todoViewModel::toggle,
                onCounter = { navController.navigate("counter") },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "details/{todoId}",
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { entry ->
            val todoId = entry.arguments?.getInt("todoId")
            val selectedTodo = todos.firstOrNull { it.id == todoId }

            TodoPage(
                todos = todos,
                selectedTodo = selectedTodo,
                showDetail = true,
                wide = wide,
                onOpen = { id -> navController.navigate("details/$id") },
                onToggle = todoViewModel::toggle,
                onCounter = { navController.navigate("counter") },
                onBack = { navController.popBackStack() }
            )
        }

        composable("counter") {
            CounterScreen(viewModel = counterViewModel)
        }
    }
}

@Composable
private fun TodoPage(
    todos: List<TodoItem>,
    selectedTodo: TodoItem?,
    showDetail: Boolean,
    wide: Boolean,
    onOpen: (Int) -> Unit,
    onToggle: (Int) -> Unit,
    onCounter: () -> Unit,
    onBack: () -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (showDetail) "Детали задачи" else "Список задач",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleLarge
            )

            TextButton(onClick = onCounter) {
                Text("Счётчик")
            }
        }

        if (wide) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                TodoListScreen(
                    todos = todos,
                    modifier = Modifier.weight(1f),
                    onOpen = onOpen,
                    onToggle = onToggle
                )

                if (showDetail && selectedTodo != null) {
                    TodoDetailScreen(
                        todo = selectedTodo,
                        onBack = onBack,
                        modifier = Modifier.weight(1f)
                    )
                } else {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Детали задачи", style = MaterialTheme.typography.titleLarge)
                        Text("Выберите задачу в списке.")
                    }
                }
            }
        } else if (showDetail && selectedTodo != null) {
            TodoDetailScreen(todo = selectedTodo, onBack = onBack)
        } else if (showDetail) {
            Text("Задача не найдена", Modifier.padding(24.dp))
        } else {
            TodoListScreen(
                todos = todos,
                modifier = Modifier.weight(1f),
                onOpen = onOpen,
                onToggle = onToggle
            )
        }
    }
}