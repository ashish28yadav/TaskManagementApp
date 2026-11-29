package com.ashish.taskmanagementapp.data.repository

import androidx.compose.ui.graphics.Color
import com.ashish.taskmanagementapp.R
import com.ashish.taskmanagementapp.data.remote.NetworkClient
import com.ashish.taskmanagementapp.data.remote.TaskApiService
import com.ashish.taskmanagementapp.data.remote.dto.ProjectDto
import com.ashish.taskmanagementapp.data.remote.dto.TaskItemDto
import com.ashish.taskmanagementapp.ui.home.HomeSampleData
import com.ashish.taskmanagementapp.ui.home.ProjectItem
import com.ashish.taskmanagementapp.ui.home.TaskGroupItem
import com.ashish.taskmanagementapp.ui.home.UserProfile
import com.ashish.taskmanagementapp.ui.task.TaskItem
import com.ashish.taskmanagementapp.ui.task.TaskSampleData
import com.ashish.taskmanagementapp.ui.task.TaskStatus

/**
 * Central Repository managing data flow between Spring Boot Backend and Jetpack Compose UI.
 * Provides fallback to sample UI data if backend is offline.
 */
class TaskRepository(
    private val apiService: TaskApiService = NetworkClient.apiService
) {

    suspend fun getUserProfile(): UserProfile {
        return try {
            val dto = apiService.getUserProfile()
            UserProfile(
                name = dto.name,
                greeting = dto.greeting,
                profileImageRes = R.drawable.female,
                hasNotifications = dto.hasNotifications
            )
        } catch (e: Exception) {
            HomeSampleData.sampleUser
        }
    }

    suspend fun getProjects(): List<ProjectItem> {
        return try {
            val dtos = apiService.getProjects()
            if (dtos.isEmpty()) HomeSampleData.sampleProjects
            else dtos.map { dto ->
                ProjectItem(
                    id = dto.id ?: "",
                    category = dto.category,
                    title = dto.title,
                    progress = dto.progress,
                    progressColor = parseColorHex(dto.progressColorHex, Color(0xFF007AFF)),
                    iconRes = parseIconRes(dto.iconResName, R.drawable.ic_briefcase),
                    iconTint = parseColorHex(dto.progressColorHex, Color(0xFFFF527B)),
                    backgroundColor = parseColorHex(dto.backgroundColorHex, Color(0xFFE8F4FE)),
                    iconBackgroundColor = parseColorHex(dto.iconBackgroundColorHex, Color(0xFFFFEAEF))
                )
            }
        } catch (e: Exception) {
            HomeSampleData.sampleProjects
        }
    }

    suspend fun getTaskGroups(): List<TaskGroupItem> {
        return try {
            val projects = getProjects()
            projects.mapIndexed { index, project ->
                TaskGroupItem(
                    id = "g${index + 1}",
                    title = project.category,
                    taskCount = (20..30).random(),
                    progress = project.progress,
                    progressColor = project.iconTint,
                    iconRes = project.iconRes,
                    iconTint = project.iconTint,
                    iconBackgroundColor = project.iconBackgroundColor
                )
            }
        } catch (e: Exception) {
            HomeSampleData.sampleTaskGroups
        }
    }

    suspend fun getTasks(): List<TaskItem> {
        return try {
            val dtos = apiService.getTasks()
            if (dtos.isEmpty()) TaskSampleData.sampleTasks
            else dtos.map { dto ->
                TaskItem(
                    id = dto.id ?: "",
                    projectCategory = dto.projectCategory,
                    title = dto.title,
                    time = dto.time,
                    status = parseTaskStatus(dto.status),
                    iconRes = parseIconRes(dto.iconResName, R.drawable.ic_briefcase),
                    iconTint = parseColorHex(dto.iconTintHex, Color(0xFFFF527B)),
                    iconBackgroundColor = parseColorHex(dto.iconBackgroundColorHex, Color(0xFFFFEAEF))
                )
            }
        } catch (e: Exception) {
            TaskSampleData.sampleTasks
        }
    }

    suspend fun createProject(category: String, title: String, description: String, startDate: String, endDate: String): Boolean {
        return try {
            val dto = ProjectDto(
                category = category,
                title = title,
                description = description,
                startDate = startDate,
                endDate = endDate,
                progress = 0.0f
            )
            apiService.createProject(dto)
            true
        } catch (e: Exception) {
            false
        }
    }

    private fun parseTaskStatus(statusStr: String): TaskStatus {
        return when (statusStr.uppercase()) {
            "DONE", "COMPLETED" -> TaskStatus.DONE
            "IN_PROGRESS" -> TaskStatus.IN_PROGRESS
            else -> TaskStatus.TO_DO
        }
    }

    private fun parseIconRes(resName: String?, defaultRes: Int): Int {
        return when (resName) {
            "ic_briefcase" -> R.drawable.ic_briefcase
            "ic_user_octagon" -> R.drawable.ic_user_octagon
            "ic_book" -> R.drawable.ic_book
            else -> defaultRes
        }
    }

    private fun parseColorHex(hexStr: String?, defaultColor: Color): Color {
        if (hexStr == null || !hexStr.startsWith("#")) return defaultColor
        return try {
            Color(android.graphics.Color.parseColor(hexStr))
        } catch (e: Exception) {
            defaultColor
        }
    }
}
