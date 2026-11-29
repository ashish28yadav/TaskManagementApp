package com.ashish.taskmanagementapp.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Data Transfer Objects for Spring Boot REST API
 */
data class UserProfileDto(
    @SerializedName("id") val id: String = "u1",
    @SerializedName("name") val name: String = "Livia Vaccaro",
    @SerializedName("greeting") val greeting: String = "Hello!",
    @SerializedName("hasNotifications") val hasNotifications: Boolean = true
)

data class ProjectDto(
    @SerializedName("id") val id: String? = null,
    @SerializedName("category") val category: String,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String? = null,
    @SerializedName("taskGroup") val taskGroup: String? = null,
    @SerializedName("startDate") val startDate: String? = null,
    @SerializedName("endDate") val endDate: String? = null,
    @SerializedName("progress") val progress: Float = 0f,
    @SerializedName("progressColorHex") val progressColorHex: String? = "#007AFF",
    @SerializedName("iconResName") val iconResName: String? = "ic_briefcase",
    @SerializedName("backgroundColorHex") val backgroundColorHex: String? = "#E8F4FE",
    @SerializedName("iconBackgroundColorHex") val iconBackgroundColorHex: String? = "#FFEAEF"
)

data class TaskItemDto(
    @SerializedName("id") val id: String? = null,
    @SerializedName("projectCategory") val projectCategory: String,
    @SerializedName("title") val title: String,
    @SerializedName("time") val time: String,
    @SerializedName("status") val status: String,
    @SerializedName("iconResName") val iconResName: String? = "ic_briefcase",
    @SerializedName("iconTintHex") val iconTintHex: String? = "#FF527B",
    @SerializedName("iconBackgroundColorHex") val iconBackgroundColorHex: String? = "#FFEAEF"
)
