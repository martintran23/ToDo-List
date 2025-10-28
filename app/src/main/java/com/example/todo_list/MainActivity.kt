package com.example.todo_list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ToDoApp()
        }
    }
}

@Composable
fun ToDoApp(todoViewModel: ToDoViewModel = viewModel()) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(todoViewModel, navController) } // <-- fixed
        composable("add") { AddScreen(todoViewModel, navController) }
    }
}

class ToDoViewModel : ViewModel() {
    var tasks = mutableStateListOf<String>()
        private set

    fun addTask(task: String) {
        if (task.isNotBlank()) {
            tasks.add(task)
        }
    }

    fun removeTask(task: String) {
        tasks.remove(task)
    }
}

@Composable
fun HomeScreen(todoViewModel: ToDoViewModel, navController: androidx.navigation.NavHostController) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = { navController.navigate("add") }) {
            Text(text = "Add Task")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(todoViewModel.tasks) { task ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = task)
                        Button(onClick = { todoViewModel.removeTask(task) }) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AddScreen(todoViewModel: ToDoViewModel, navController: androidx.navigation.NavHostController) {
    var taskText by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextField(
            value = taskText,
            onValueChange = { taskText = it },
            label = { Text("New Task") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                todoViewModel.addTask(taskText)
                taskText = ""
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Task")
        }
    }
}
