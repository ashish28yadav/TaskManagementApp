package com.ashish.taskmanagementapp.ui.task

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ashish.taskmanagementapp.ui.home.NavTab
import com.ashish.taskmanagementapp.ui.home.components.BottomNavigationBar
import com.ashish.taskmanagementapp.ui.task.components.DateSelectorRow
import com.ashish.taskmanagementapp.ui.task.components.FilterChipRow
import com.ashish.taskmanagementapp.ui.task.components.TaskCard
import com.ashish.taskmanagementapp.ui.task.components.TaskTopAppBar
import com.ashish.taskmanagementapp.ui.theme.TaskManagementAppTheme

/**
 * Today's Tasks Screen Composable matching target design image.
 * Assembles TopBar, DateSelectorRow, FilterChipRow, TaskCard list, and BottomNavigationBar.
 */
@Composable
fun TodaysTasksScreen(
    modifier: Modifier = Modifier,
    dates: List<DateItem> = TaskSampleData.sampleDates,
    filterTabs: List<String> = TaskSampleData.sampleFilterTabs,
    tasks: List<TaskItem> = TaskSampleData.sampleTasks,
    onBackClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onTaskClick: (TaskItem) -> Unit = {},
    onAddClick: () -> Unit = {},
    onTabSelected: (NavTab) -> Unit = {}
) {
    var selectedDateId by remember { mutableStateOf("d3") } // May 25 Sun selected by default
    var selectedFilterTab by remember { mutableStateOf("All") }
    var selectedNavTab by remember { mutableStateOf(NavTab.CALENDAR) }

    // Filter tasks based on selected tab
    val filteredTasks = remember(selectedFilterTab, tasks) {
        when (selectedFilterTab) {
            "To do" -> tasks.filter { it.status == TaskStatus.TO_DO }
            "In Progress" -> tasks.filter { it.status == TaskStatus.IN_PROGRESS }
            "Completed" -> tasks.filter { it.status == TaskStatus.DONE }
            else -> tasks
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // --- SOFT BACKGROUND GRADIENT GLOWS ---

        // Top Left Soft Mint Green Glow
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = (-40).dp, y = 0.dp)
                .requiredSize(180.dp)
                .clip(CircleShape)
                .blur(80.dp)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFE8F8F0).copy(alpha = 0.8f),
                            Color.Transparent
                        )
                    )
                )
        )

        // Middle Right Soft Yellow Glow
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 50.dp, y = 300.dp)
                .requiredSize(160.dp)
                .clip(CircleShape)
                .blur(80.dp)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFFFDE7).copy(alpha = 0.7f),
                            Color.Transparent
                        )
                    )
                )
        )

        // Lower Soft Lavender Glow
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-30).dp, y = (-100).dp)
                .requiredSize(180.dp)
                .clip(CircleShape)
                .blur(80.dp)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFF3E8FF).copy(alpha = 0.7f),
                            Color.Transparent
                        )
                    )
                )
        )

        // Screen Content Column with LazyColumn
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // 1. Top Bar
            TaskTopAppBar(
                onBackClick = onBackClick,
                onNotificationClick = onNotificationClick
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 2. Date Selector Row
            DateSelectorRow(
                dates = dates,
                selectedDateId = selectedDateId,
                onDateSelected = { date ->
                    selectedDateId = date.id
                }
            )

            Spacer(modifier = Modifier.height(18.dp))

            // 3. Filter Chip Row
            FilterChipRow(
                tabs = filterTabs,
                selectedTab = selectedFilterTab,
                onTabSelected = { tab ->
                    selectedFilterTab = tab
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 4. Task Cards List
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 84.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(filteredTasks) { task ->
                    TaskCard(
                        task = task,
                        onClick = { onTaskClick(task) }
                    )
                }
            }
        }

        // 5. Bottom Navigation Bar Anchored at Bottom
        BottomNavigationBar(
            selectedTab = selectedNavTab,
            onTabSelected = { tab ->
                selectedNavTab = tab
                onTabSelected(tab)
            },
            onAddClick = onAddClick,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Preview(showBackground = true, widthDp = 375, heightDp = 812)
@Composable
private fun TodaysTasksScreenPreview() {
    TaskManagementAppTheme {
        TodaysTasksScreen()
    }
}
