package com.ashish.taskmanagementapp.data.remote

import com.ashish.taskmanagementapp.data.remote.dto.ProjectDto
import com.ashish.taskmanagementapp.data.remote.dto.TaskItemDto
import com.ashish.taskmanagementapp.data.remote.dto.UserProfileDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * Retrofit REST API Interface connecting Android Frontend to Spring Boot Backend.
 */
interface TaskApiService {

    @GET("api/user/profile")
    suspend fun getUserProfile(): UserProfileDto

    @GET("api/projects")
    suspend fun getProjects(): List<ProjectDto>

    @POST("api/projects")
    suspend fun createProject(@Body project: ProjectDto): ProjectDto

    @GET("api/tasks")
    suspend fun getTasks(): List<TaskItemDto>

    @POST("api/tasks")
    suspend fun createTask(@Body task: TaskItemDto): TaskItemDto
}
