package com.ashish.taskmanagementapp.ui.task

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashish.taskmanagementapp.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TasksUiState(
    val isLoading: Boolean = true,
    val dates: List<DateItem> = TaskSampleData.sampleDates,
    val selectedDateId: String = "d3",
    val filterTabs: List<String> = TaskSampleData.sampleFilterTabs,
    val selectedFilterTab: String = "All",
    val tasks: List<TaskItem> = TaskSampleData.sampleTasks,
    val error: String? = null
)

/**
 * ViewModel for Today's Tasks Screen connecting Spring Boot REST API & TaskRepository to Compose UI.
 */
class TodaysTasksViewModel(
    private val repository: TaskRepository = TaskRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(TasksUiState())
    val uiState: StateFlow<TasksUiState> = _uiState.asStateFlow()

    init {
        loadTasksData()
    }

    fun loadTasksData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val tasksList = repository.getTasks()
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    tasks = tasksList
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.localizedMessage
                )
            }
        }
    }

    fun selectDate(dateId: String) {
        _uiState.value = _uiState.value.copy(selectedDateId = dateId)
    }

    fun selectFilterTab(tab: String) {
        _uiState.value = _uiState.value.copy(selectedFilterTab = tab)
    }
}
