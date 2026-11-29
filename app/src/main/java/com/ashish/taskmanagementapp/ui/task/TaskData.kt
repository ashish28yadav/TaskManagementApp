package com.ashish.taskmanagementapp.ui.task

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.graphics.Color
import com.ashish.taskmanagementapp.R

/**
 * Data models for Today's Tasks Screen using user's renamed PNG icon resources.
 */
data class DateItem(
    val id: String,
    val month: String,
    val dayNumber: String,
    val dayOfWeek: String,
    val isSelected: Boolean = false
)

enum class TaskStatus(
    val label: String,
    val backgroundColor: Color,
    val textColor: Color
) {
    DONE("Done", Color(0xFFF3F0FF), Color(0xFF5E3BF6)),
    IN_PROGRESS("In Progress", Color(0xFFFFE5D9), Color(0xFFFF6B4A)),
    TO_DO("To-do", Color(0xFFE3F2FD), Color(0xFF007AFF))
}

data class TaskItem(
    val id: String,
    val projectCategory: String,
    val title: String,
    val time: String,
    val status: TaskStatus,
    val iconRes: Int,
    val iconTint: Color,
    val iconBackgroundColor: Color
)

object TaskSampleData {
    val sampleDates = listOf(
        DateItem("d1", "May", "23", "Fri", isSelected = false),
        DateItem("d2", "May", "24", "Sat", isSelected = false),
        DateItem("d3", "May", "25", "Sun", isSelected = true),
        DateItem("d4", "May", "26", "Mon", isSelected = false),
        DateItem("d5", "May", "27", "Tue", isSelected = false)
    )

    val sampleFilterTabs = listOf("All", "To do", "In Progress", "Completed")

    val sampleTasks = mutableStateListOf(
        TaskItem(
            id = "t1",
            projectCategory = "Grocery shopping app design",
            title = "Market Research",
            time = "10:00 AM",
            status = TaskStatus.DONE,
            iconRes = R.drawable.briefcase,
            iconTint = Color(0xFFFF527B),
            iconBackgroundColor = Color(0xFFFFEAEF)
        ),
        TaskItem(
            id = "t2",
            projectCategory = "Grocery shopping app design",
            title = "Competitive Analysis",
            time = "12:00 PM",
            status = TaskStatus.IN_PROGRESS,
            iconRes = R.drawable.briefcase,
            iconTint = Color(0xFFFF527B),
            iconBackgroundColor = Color(0xFFFFEAEF)
        ),
        TaskItem(
            id = "t3",
            projectCategory = "Uber Eats redesign challange",
            title = "Create Low-fidelity Wireframe",
            time = "07:00 PM",
            status = TaskStatus.TO_DO,
            iconRes = R.drawable.user_octagon,
            iconTint = Color(0xFF6C38FF),
            iconBackgroundColor = Color(0xFFEAE5FF)
        ),
        TaskItem(
            id = "t4",
            projectCategory = "About design sprint",
            title = "How to pitch a Design Sprint",
            time = "09:00 PM",
            status = TaskStatus.TO_DO,
            iconRes = R.drawable.user_octagon,
            iconTint = Color(0xFFFF8A00),
            iconBackgroundColor = Color(0xFFFFE8D6)
        )
    )

    fun toggleTaskStatus(taskId: String) {
        val index = sampleTasks.indexOfFirst { it.id == taskId }
        if (index != -1) {
            val currentTask = sampleTasks[index]
            val nextStatus = when (currentTask.status) {
                TaskStatus.TO_DO -> TaskStatus.IN_PROGRESS
                TaskStatus.IN_PROGRESS -> TaskStatus.DONE
                TaskStatus.DONE -> TaskStatus.TO_DO
            }
            sampleTasks[index] = currentTask.copy(status = nextStatus)
        }
    }
}
