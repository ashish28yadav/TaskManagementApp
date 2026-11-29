package com.ashish.taskmanagementapp.ui.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashish.taskmanagementapp.ui.home.TaskGroupItem
import com.ashish.taskmanagementapp.ui.theme.AppColors
import com.ashish.taskmanagementapp.ui.theme.AppTypes

/**
 * Task Groups Section Composable matching target design image.
 */
@Composable
fun TaskGroupsSection(
    taskGroups: List<TaskGroupItem>,
    onTaskGroupClick: (TaskGroupItem) -> Unit,
    modifier: Modifier = Modifier,
    totalCount: Int = 4
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        // Section Header Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Task Groups",
                color = AppColors.color_Color_Black,
                style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Count Badge Pill
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF0EBFD)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = totalCount.toString(),
                    color = Color(0xFF5E3BF6),
                    style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Task Group Cards Column
        Column {
            taskGroups.forEach { taskGroup ->
                TaskGroupCard(
                    taskGroup = taskGroup,
                    onClick = { onTaskGroupClick(taskGroup) }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

/**
 * Single Task Group Card Composable.
 */
@Composable
fun TaskGroupCard(
    taskGroup: TaskGroupItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon Container on Left
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(taskGroup.iconBackgroundColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = taskGroup.iconRes),
                    contentDescription = taskGroup.title,
                    tint = taskGroup.iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Title & Task Count
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = taskGroup.title,
                    color = AppColors.color_Color_Black,
                    style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "${taskGroup.taskCount} Tasks",
                    color = AppColors.color_Color_Secondery,
                    style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                        fontSize = 13.sp
                    )
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Circular Progress Indicator on Right with Custom Arc Colors
            CustomCircularProgressIndicator(
                progress = taskGroup.progress,
                size = 48.dp,
                strokeWidth = 4.dp,
                progressColor = taskGroup.progressColor,
                trackColor = taskGroup.progressColor.copy(alpha = 0.2f),
                showText = true,
                textColor = AppColors.color_Color_Black,
                textStyle = AppTypes.type_Lexend_Deca_Semi_Bold_19px.copy(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}
