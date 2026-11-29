package com.ashish.taskmanagementapp.ui.home

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.graphics.Color
import com.ashish.taskmanagementapp.R

/**
 * Data models for Home Dashboard utilizing user's renamed PNG icon resources.
 */
data class UserProfile(
    val name: String = "Livia Vaccaro",
    val greeting: String = "Hello!",
    val profileImageRes: Int = R.drawable.female,
    val hasNotifications: Boolean = true
)

data class ProjectItem(
    val id: String,
    val category: String,
    val title: String,
    val progress: Float, // 0.0 to 1.0
    val progressColor: Color,
    val iconRes: Int,
    val iconTint: Color,
    val backgroundColor: Color,
    val iconBackgroundColor: Color
)

data class TaskGroupItem(
    val id: String,
    val title: String,
    val taskCount: Int,
    val progress: Float, // 0.0 to 1.0
    val progressColor: Color,
    val iconRes: Int,
    val iconTint: Color,
    val iconBackgroundColor: Color
)

enum class NavTab {
    HOME,
    CALENDAR,
    DOCUMENTS,
    PROFILE
}

/**
 * Sample Data Manager with dynamic list mutation support.
 */
object HomeSampleData {
    val sampleUser = UserProfile()

    val sampleProjects = mutableStateListOf(
        ProjectItem(
            id = "1",
            category = "Office Project",
            title = "Grocery shopping app\ndesign",
            progress = 0.70f,
            progressColor = Color(0xFF007AFF),
            iconRes = R.drawable.briefcase,
            iconTint = Color(0xFFFF527B),
            backgroundColor = Color(0xFFE8F4FE),
            iconBackgroundColor = Color(0xFFFFEAEF)
        ),
        ProjectItem(
            id = "2",
            category = "Personal Project",
            title = "Uber Eats redesign\nchallange",
            progress = 0.52f,
            progressColor = Color(0xFFFF6B4A),
            iconRes = R.drawable.user_octagon,
            iconTint = Color(0xFFFF6B4A),
            backgroundColor = Color(0xFFFFF0E6),
            iconBackgroundColor = Color(0xFFFFE5D9)
        ),
        ProjectItem(
            id = "3",
            category = "Daily Study",
            title = "Jetpack Compose\nMasterclass",
            progress = 0.87f,
            progressColor = Color(0xFF7E57C2),
            iconRes = R.drawable.user_octagon,
            iconTint = Color(0xFF7E57C2),
            backgroundColor = Color(0xFFF3E8FF),
            iconBackgroundColor = Color(0xFFE2CCFF)
        )
    )

    val sampleTaskGroups = mutableStateListOf(
        TaskGroupItem(
            id = "g1",
            title = "Office Project",
            taskCount = 23,
            progress = 0.70f,
            progressColor = Color(0xFFFF527B),
            iconRes = R.drawable.briefcase,
            iconTint = Color(0xFFFF527B),
            iconBackgroundColor = Color(0xFFFFEAEF)
        ),
        TaskGroupItem(
            id = "g2",
            title = "Personal Project",
            taskCount = 30,
            progress = 0.52f,
            progressColor = Color(0xFF6C38FF),
            iconRes = R.drawable.user_octagon,
            iconTint = Color(0xFF6C38FF),
            iconBackgroundColor = Color(0xFFEAE5FF)
        ),
        TaskGroupItem(
            id = "g3",
            title = "Daily Study",
            taskCount = 30,
            progress = 0.87f,
            progressColor = Color(0xFFFF8A00),
            iconRes = R.drawable.user_octagon,
            iconTint = Color(0xFFFF8A00),
            iconBackgroundColor = Color(0xFFFFE8D6)
        ),
        TaskGroupItem(
            id = "g4",
            title = "Daily Study",
            taskCount = 3,
            progress = 0.87f,
            progressColor = Color(0xFFECB800),
            iconRes = R.drawable.user_octagon,
            iconTint = Color(0xFFECB800),
            iconBackgroundColor = Color(0xFFFFFDE7)
        )
    )

    fun addNewProject(taskGroup: String, projectName: String) {
        val newProject = ProjectItem(
            id = System.currentTimeMillis().toString(),
            category = taskGroup,
            title = projectName,
            progress = 0.05f,
            progressColor = Color(0xFF007AFF),
            iconRes = R.drawable.briefcase,
            iconTint = Color(0xFFFF527B),
            backgroundColor = Color(0xFFE8F4FE),
            iconBackgroundColor = Color(0xFFFFEAEF)
        )
        sampleProjects.add(0, newProject)
    }
}
