package com.ashish.taskmanagementapp.ui.project

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashish.taskmanagementapp.ui.project.components.AddProjectTopAppBar
import com.ashish.taskmanagementapp.ui.project.components.DatePickerField
import com.ashish.taskmanagementapp.ui.project.components.DescriptionInputField
import com.ashish.taskmanagementapp.ui.project.components.ProjectCreatedSuccessDialog
import com.ashish.taskmanagementapp.ui.project.components.ProjectLogoField
import com.ashish.taskmanagementapp.ui.project.components.ProjectNameInputField
import com.ashish.taskmanagementapp.ui.project.components.TaskGroupDropdownField
import com.ashish.taskmanagementapp.ui.theme.AppColors
import com.ashish.taskmanagementapp.ui.theme.AppTypes
import com.ashish.taskmanagementapp.ui.theme.TaskManagementAppTheme

/**
 * Add Project Screen Composable matching target design image.
 * Assembles TopBar, TaskGroupDropdown, ProjectNameInput, DescriptionInput,
 * Start/End DatePickers, ProjectLogoField, Add Project CTA Button, and Success Dialog.
 */
@Composable
fun AddProjectScreen(
    modifier: Modifier = Modifier,
    initialState: ProjectFormState = ProjectFormState(),
    onBackClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onChangeLogoClick: () -> Unit = {},
    onAddProjectClick: (ProjectFormState) -> Unit = {}
) {
    var taskGroup by remember { mutableStateOf(initialState.taskGroup) }
    var projectName by remember { mutableStateOf(initialState.projectName) }
    var description by remember { mutableStateOf(initialState.description) }
    var startDate by remember { mutableStateOf(initialState.startDate) }
    var endDate by remember { mutableStateOf(initialState.endDate) }
    var showSuccessDialog by remember { mutableStateOf(false) }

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

        // Middle Right Soft Warm Yellow/Orange Glow
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 50.dp, y = 350.dp)
                .requiredSize(180.dp)
                .clip(CircleShape)
                .blur(80.dp)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFFF8E1).copy(alpha = 0.8f),
                            Color.Transparent
                        )
                    )
                )
        )

        // Vertically Scrollable Content Column
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 32.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // 1. Top Bar
            AddProjectTopAppBar(
                onBackClick = onBackClick,
                onNotificationClick = onNotificationClick
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Form Content Container
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
            ) {
                // 2. Task Group Dropdown
                TaskGroupDropdownField(
                    selectedGroup = taskGroup,
                    iconRes = initialState.taskGroupIconRes,
                    onClick = {
                        // Cycle Task Groups
                        taskGroup = when (taskGroup) {
                            "Work" -> "Personal"
                            "Personal" -> "Study"
                            else -> "Work"
                        }
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 3. Project Name Input
                ProjectNameInputField(
                    value = projectName,
                    onValueChange = { projectName = it }
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 4. Description Input
                DescriptionInputField(
                    value = description,
                    onValueChange = { description = it }
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 5. Start Date Picker
                DatePickerField(
                    label = "Start Date",
                    dateValue = startDate,
                    onClick = { /* Start Date Picker */ }
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 6. End Date Picker
                DatePickerField(
                    label = "End Date",
                    dateValue = endDate,
                    onClick = { /* End Date Picker */ }
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 7. Project Logo Field
                ProjectLogoField(
                    logoRes = initialState.logoRes,
                    onChangeLogoClick = onChangeLogoClick
                )

                Spacer(modifier = Modifier.height(32.dp))

                // 8. Primary CTA Button: "Add Project"
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    // Soft Purple Shadow Glow under Button
                    Box(
                        modifier = Modifier
                            .offset(y = 10.dp)
                            .width(280.dp)
                            .height(28.dp)
                            .blur(radius = 20.dp)
                            .background(
                                color = AppColors.color_Color_Primary.copy(alpha = 0.4f),
                                shape = RoundedCornerShape(18.dp)
                            )
                    )

                    // Button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(AppColors.color_Color_Primary)
                            .clickable(
                                role = Role.Button,
                                onClick = {
                                    if (projectName.isNotBlank()) {
                                        showSuccessDialog = true
                                    }
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Add Project",
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            style = AppTypes.type_Lexend_Deca_Semi_Bold_19px.copy(
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }
        }

        // Success Dialog Overlay
        if (showSuccessDialog) {
            ProjectCreatedSuccessDialog(
                projectName = projectName,
                onDismiss = {
                    showSuccessDialog = false
                    onAddProjectClick(
                        ProjectFormState(
                            taskGroup = taskGroup,
                            projectName = projectName,
                            description = description,
                            startDate = startDate,
                            endDate = endDate
                        )
                    )
                }
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 375, heightDp = 812)
@Composable
private fun AddProjectScreenPreview() {
    TaskManagementAppTheme {
        AddProjectScreen()
    }
}
