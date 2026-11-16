package com.ashish.taskmanagementapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.ashish.taskmanagementapp.ui.home.HomeScreen
import com.ashish.taskmanagementapp.ui.start.LetsStartScreen
import com.ashish.taskmanagementapp.ui.theme.TaskManagementAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskManagementAppTheme {
                var currentScreen by remember { mutableStateOf("start") }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    when (currentScreen) {
                        "start" -> {
                            LetsStartScreen(
                                onStartClick = {
                                    currentScreen = "home"
                                },
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                        "home" -> {
                            HomeScreen(
                                modifier = Modifier.padding(innerPadding),
                                onNotificationClick = {
                                    Toast.makeText(this, "Notifications clicked", Toast.LENGTH_SHORT).show()
                                },
                                onViewTaskClick = {
                                    Toast.makeText(this, "View Today's Tasks clicked", Toast.LENGTH_SHORT).show()
                                },
                                onProjectClick = { project ->
                                    Toast.makeText(this, "Selected: ${project.title}", Toast.LENGTH_SHORT).show()
                                },
                                onTaskGroupClick = { taskGroup ->
                                    Toast.makeText(this, "Task Group: ${taskGroup.title}", Toast.LENGTH_SHORT).show()
                                },
                                onAddClick = {
                                    Toast.makeText(this, "Create New Task clicked", Toast.LENGTH_SHORT).show()
                                },
                                onTabSelected = { tab ->
                                    Toast.makeText(this, "Navigated to: ${tab.name}", Toast.LENGTH_SHORT).show()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
