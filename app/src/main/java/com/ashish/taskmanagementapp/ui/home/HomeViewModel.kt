package com.ashish.taskmanagementapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashish.taskmanagementapp.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = true,
    val userProfile: UserProfile = HomeSampleData.sampleUser,
    val projects: List<ProjectItem> = HomeSampleData.sampleProjects,
    val taskGroups: List<TaskGroupItem> = HomeSampleData.sampleTaskGroups,
    val error: String? = null
)

/**
 * ViewModel for Home Dashboard connecting Spring Boot REST API & TaskRepository to Compose UI.
 */
class HomeViewModel(
    private val repository: TaskRepository = TaskRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    fun loadDashboardData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val user = repository.getUserProfile()
                val projects = repository.getProjects()
                val taskGroups = repository.getTaskGroups()

                _uiState.value = HomeUiState(
                    isLoading = false,
                    userProfile = user,
                    projects = projects,
                    taskGroups = taskGroups
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.localizedMessage
                )
            }
        }
    }
}
