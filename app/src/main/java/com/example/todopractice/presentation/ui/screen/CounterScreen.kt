package com.example.todopractice.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todopractice.presentation.viewmodel.CounterViewModel

@Composable
fun CounterScreen(viewModel: CounterViewModel) {
    Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Счётчик: ${viewModel.count}")

        Button(onClick = viewModel::increment) {
            Text("Увеличить")
        }
    }
}