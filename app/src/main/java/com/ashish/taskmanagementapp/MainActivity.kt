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
import com.ashish.taskmanagementapp.ui.documents.DocumentsScreen
import com.ashish.taskmanagementapp.ui.home.HomeScreen
import com.ashish.taskmanagementapp.ui.home.HomeSampleData
import com.ashish.taskmanagementapp.ui.home.NavTab
import com.ashish.taskmanagementapp.ui.profile.ProfileScreen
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
                    val modifier = Modifier
                        .fillMaxSize()
                        .padding(top = innerPadding.calculateTopPadding())

                    when (currentScreen) {
                        "start" -> {
                            LetsStartScreen(
                                onStartClick = {
                                    currentScreen = "home"
                                },
                                modifier = modifier
                            )
                        }
                        "home" -> {
                            HomeScreen(
                                modifier = modifier,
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
                                    when (tab) {
                                        NavTab.HOME -> currentScreen = "home"
                                        NavTab.CALENDAR -> currentScreen = "tasks"
                                        NavTab.DOCUMENTS -> currentScreen = "documents"
                                        NavTab.PROFILE -> currentScreen = "profile"
                                    }
                                }
                            )
                        }
                        "tasks" -> {
                            TodaysTasksScreen(
                                modifier = modifier,
                                onBackClick = {
                                    currentScreen = "home"
                                },
                                onNotificationClick = {
                                    Toast.makeText(this, "Notifications Checked", Toast.LENGTH_SHORT).show()
                                },
                                onTaskClick = { task ->
                                    TaskSampleData.toggleTaskStatus(task.id)
                                    Toast.makeText(this, "Task '${task.title}' updated!", Toast.LENGTH_SHORT).show()
                                },
                                onAddClick = {
                                    currentScreen = "add_project"
                                },
                                onTabSelected = { tab ->
                                    when (tab) {
                                        NavTab.HOME -> currentScreen = "home"
                                        NavTab.CALENDAR -> currentScreen = "tasks"
                                        NavTab.DOCUMENTS -> currentScreen = "documents"
                                        NavTab.PROFILE -> currentScreen = "profile"
                                    }
                                }
                            )
                        }
                        "add_project" -> {
                            AddProjectScreen(
                                modifier = modifier,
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
                        "documents" -> {
                            DocumentsScreen(
                                modifier = modifier,
                                onBackClick = {
                                    currentScreen = "home"
                                },
                                onNotificationClick = {
                                    Toast.makeText(this, "Notifications Checked", Toast.LENGTH_SHORT).show()
                                },
                                onAddClick = {
                                    currentScreen = "add_project"
                                },
                                onTabSelected = { tab ->
                                    when (tab) {
                                        NavTab.HOME -> currentScreen = "home"
                                        NavTab.CALENDAR -> currentScreen = "tasks"
                                        NavTab.DOCUMENTS -> currentScreen = "documents"
                                        NavTab.PROFILE -> currentScreen = "profile"
                                    }
                                }
                            )
                        }
                        "profile" -> {
                            ProfileScreen(
                                modifier = modifier,
                                onBackClick = {
                                    currentScreen = "home"
                                },
                                onNotificationClick = {
                                    Toast.makeText(this, "Notifications Checked", Toast.LENGTH_SHORT).show()
                                },
                                onAddClick = {
                                    currentScreen = "add_project"
                                },
                                onTabSelected = { tab ->
                                    when (tab) {
                                        NavTab.HOME -> currentScreen = "home"
                                        NavTab.CALENDAR -> currentScreen = "tasks"
                                        NavTab.DOCUMENTS -> currentScreen = "documents"
                                        NavTab.PROFILE -> currentScreen = "profile"
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
