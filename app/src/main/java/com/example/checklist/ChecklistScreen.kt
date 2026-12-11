package com.example.checklist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun ChecklistScreen(viewModel: ChecklistViewModel = viewModel()) {


    val done = viewModel.tasks.count{it.isDone}
    val total = viewModel.tasks.size

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = viewModel.task,
            onValueChange = { viewModel.onTaskChange(newTask = it) },
            label = { Text(text = "Type task") }
        )

        Spacer(modifier = Modifier.height(5.dp))

        Button(
            onClick = { viewModel.addTask() }
        ) {
            Text(
                text = "Add"
            )
        }

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = "${done} of ${total} done",
            )

        Spacer(modifier = Modifier.height(5.dp))


        LazyColumn{
            items(viewModel.tasks){ oneTask ->
                Row() {
                    Checkbox(
                        checked = oneTask.isDone,
                        onCheckedChange = { viewModel.toggleTask(oneTask) }
                    )
                    Text(text = oneTask.title)
                }
                
            }
        }
    }

}