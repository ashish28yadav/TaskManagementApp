package com.ashish.taskmanagementapp.ui.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashish.taskmanagementapp.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AddProjectUiState(
    val isSubmitting: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel for Add Project Screen connecting Spring Boot REST API & TaskRepository to Compose UI.
 */
class AddProjectViewModel(
    private val repository: TaskRepository = TaskRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddProjectUiState())
    val uiState: StateFlow<AddProjectUiState> = _uiState.asStateFlow()

    fun submitProject(formState: ProjectFormState, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.value = AddProjectUiState(isSubmitting = true)
            val success = repository.createProject(
                category = formState.taskGroup,
                title = formState.projectName,
                description = formState.description,
                startDate = formState.startDate,
                endDate = formState.endDate
            )
            if (success) {
                _uiState.value = AddProjectUiState(isSubmitting = false, isSuccess = true)
                onSuccess()
            } else {
                _uiState.value = AddProjectUiState(isSubmitting = false, error = "Failed to submit project to backend")
            }
        }
    }
}
