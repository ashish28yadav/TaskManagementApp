package com.ashish.taskmanagementapp.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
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
import com.ashish.taskmanagementapp.ui.home.components.BottomNavigationBar
import com.ashish.taskmanagementapp.ui.home.components.InProgressSection
import com.ashish.taskmanagementapp.ui.home.components.ProductivitySummaryCard
import com.ashish.taskmanagementapp.ui.home.components.ProfileHeader
import com.ashish.taskmanagementapp.ui.home.components.TaskGroupsSection
import com.ashish.taskmanagementapp.ui.theme.TaskManagementAppTheme

/**
 * Home Dashboard Screen for Task Management Application.
 * Faithfully matches target design image with soft background gradient glows,
 * Livia Vaccaro photo avatar, productivity card, in-progress projects, task groups,
 * and translucent bottom navigation.
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    userProfile: UserProfile = HomeSampleData.sampleUser,
    projects: List<ProjectItem> = HomeSampleData.sampleProjects,
    taskGroups: List<TaskGroupItem> = HomeSampleData.sampleTaskGroups,
    onNotificationClick: () -> Unit = {},
    onViewTaskClick: () -> Unit = {},
    onProjectClick: (ProjectItem) -> Unit = {},
    onTaskGroupClick: (TaskGroupItem) -> Unit = {},
    onAddClick: () -> Unit = {},
    onTabSelected: (NavTab) -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf(NavTab.HOME) }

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

        // Middle Right Soft Warm Yellow Glow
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

        // Vertically Scrollable Dashboard Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 84.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // 1. Top Profile Header
            ProfileHeader(
                userProfile = userProfile,
                onNotificationClick = onNotificationClick
            )

            // 2. Productivity Summary Card
            ProductivitySummaryCard(
                onViewTaskClick = onViewTaskClick,
                progress = 0.85f
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 3. In Progress Section
            InProgressSection(
                projects = projects,
                onProjectClick = onProjectClick,
                totalCount = 6
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 4. Task Groups Section
            TaskGroupsSection(
                taskGroups = taskGroups,
                onTaskGroupClick = onTaskGroupClick,
                totalCount = 4
            )
        }

        // 5. Bottom Navigation Bar Anchored at Screen Bottom
        BottomNavigationBar(
            selectedTab = selectedTab,
            onTabSelected = { tab ->
                selectedTab = tab
                onTabSelected(tab)
            },
            onAddClick = onAddClick,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Preview(showBackground = true, widthDp = 375, heightDp = 812)
@Composable
private fun HomeScreenPreview() {
    TaskManagementAppTheme {
        HomeScreen()
    }
}
