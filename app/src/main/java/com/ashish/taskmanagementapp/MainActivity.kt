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
import com.ashish.taskmanagementapp.ui.home.HomeSampleData
import com.ashish.taskmanagementapp.ui.home.NavTab
import com.ashish.taskmanagementapp.ui.project.AddProjectScreen
import com.ashish.taskmanagementapp.ui.start.LetsStartScreen
import com.ashish.taskmanagementapp.ui.task.TaskSampleData
import com.ashish.taskmanagementapp.ui.task.TodaysTasksScreen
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
                                    Toast.makeText(this, "Notifications Checked", Toast.LENGTH_SHORT).show()
                                },
                                onViewTaskClick = {
                                    currentScreen = "tasks"
                                },
                                onProjectClick = { project ->
                                    Toast.makeText(this, "Opening Project: ${project.title}", Toast.LENGTH_SHORT).show()
                                    currentScreen = "tasks"
                                },
                                onTaskGroupClick = { taskGroup ->
                                    Toast.makeText(this, "Opening Group: ${taskGroup.title}", Toast.LENGTH_SHORT).show()
                                    currentScreen = "tasks"
                                },
                                onAddClick = {
                                    currentScreen = "add_project"
                                },
                                onTabSelected = { tab ->
                                    if (tab == NavTab.CALENDAR) {
                                        currentScreen = "tasks"
                                    } else if (tab == NavTab.HOME) {
                                        currentScreen = "home"
                                    } else {
                                        Toast.makeText(this, "Navigated to: ${tab.name}", Toast.LENGTH_SHORT).show()
                                    }
                                }
                            )
                        }
                        "tasks" -> {
                            TodaysTasksScreen(
                                modifier = Modifier.padding(innerPadding),
                                onBackClick = {
                                    currentScreen = "home"
                                },
                                onNotificationClick = {
                                    Toast.makeText(this, "Notifications Checked", Toast.LENGTH_SHORT).show()
                                },
                                onTaskClick = { task ->
                                    TaskSampleData.toggleTaskStatus(task.id)
                                    Toast.makeText(this, "Task '${task.title}' status updated!", Toast.LENGTH_SHORT).show()
                                },
                                onAddClick = {
                                    currentScreen = "add_project"
                                },
                                onTabSelected = { tab ->
                                    if (tab == NavTab.HOME) {
                                        currentScreen = "home"
                                    } else {
                                        Toast.makeText(this, "Navigated to: ${tab.name}", Toast.LENGTH_SHORT).show()
                                    }
                                }
                            )
                        }
                        "add_project" -> {
                            AddProjectScreen(
                                modifier = Modifier.padding(innerPadding),
                                onBackClick = {
                                    currentScreen = "home"
                                },
                                onNotificationClick = {
                                    Toast.makeText(this, "Notifications Checked", Toast.LENGTH_SHORT).show()
                                },
                                onChangeLogoClick = {
                                    Toast.makeText(this, "Change Logo Selected", Toast.LENGTH_SHORT).show()
                                },
                                onAddProjectClick = { form ->
                                    HomeSampleData.addNewProject(form.taskGroup, form.projectName)
                                    Toast.makeText(this, "Project '${form.projectName}' Added to Dashboard!", Toast.LENGTH_SHORT).show()
                                    currentScreen = "home"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
