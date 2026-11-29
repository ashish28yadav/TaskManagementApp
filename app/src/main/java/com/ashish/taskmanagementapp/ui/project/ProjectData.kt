package com.ashish.taskmanagementapp.ui.project

import com.ashish.taskmanagementapp.R

/**
 * Form state for Add Project Screen, structured for future Room DB & ViewModel integration.
 */
data class ProjectFormState(
    val taskGroup: String = "Work",
    val taskGroupIconRes: Int = R.drawable.briefcase,
    val projectName: String = "Grocery Shopping App",
    val description: String = "This application is designed for super shops. By using this application they can enlist all their products in one place and can deliver. Customers will get a one-stop solution for their daily shopping.",
    val startDate: String = "01 May, 2022",
    val endDate: String = "30 June, 2022",
    val logoRes: Int = R.drawable.ic_project_logo
)
