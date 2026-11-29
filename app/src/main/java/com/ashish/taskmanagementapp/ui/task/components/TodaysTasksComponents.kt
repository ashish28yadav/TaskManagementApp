package com.ashish.taskmanagementapp.ui.task.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashish.taskmanagementapp.R
import com.ashish.taskmanagementapp.ui.task.DateItem
import com.ashish.taskmanagementapp.ui.task.TaskItem
import com.ashish.taskmanagementapp.ui.theme.AppColors
import com.ashish.taskmanagementapp.ui.theme.AppTypes

/**
 * Top Bar Composable for Today's Tasks Screen with back button, title, and top-right notification bell icon.
 */
@Composable
fun TaskTopAppBar(
    onBackClick: () -> Unit,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Back Button
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .clickable(onClick = onBackClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = "Navigate back",
                tint = AppColors.color_Color_Black,
                modifier = Modifier.size(24.dp)
            )
        }

        // Title: "Today's Tasks"
        Text(
            text = "Today’s Tasks",
            color = AppColors.color_Color_Black,
            style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f)
        )

        // Notification Bell Icon with Purple Dot in Top Right
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .clickable(onClick = onNotificationClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_notification_bell),
                contentDescription = "Notifications",
                tint = AppColors.color_Color_Black,
                modifier = Modifier.size(24.dp)
            )

            Box(
                modifier = Modifier
                    .size(8.dp)
                    .align(Alignment.TopEnd)
                    .padding(top = 2.dp, end = 2.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF5E3BF6))
            )
        }
    }
}

/**
 * Horizontal Date Selector Row Composable.
 */
@Composable
fun DateSelectorRow(
    dates: List<DateItem>,
    selectedDateId: String,
    onDateSelected: (DateItem) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(dates) { date ->
            val isSelected = date.id == selectedDateId
            DateCard(
                date = date,
                isSelected = isSelected,
                onClick = { onDateSelected(date) }
            )
        }
    }
}

@Composable
fun DateCard(
    date: DateItem,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (isSelected) Color(0xFF5E3BF6) else Color.White
    val monthColor = if (isSelected) Color.White.copy(alpha = 0.9f) else AppColors.color_Color_Secondery
    val numberColor = if (isSelected) Color.White else AppColors.color_Color_Black
    val dayColor = if (isSelected) Color.White.copy(alpha = 0.9f) else AppColors.color_Color_Secondery

    Box(
        modifier = modifier
            .width(62.dp)
            .height(98.dp)
            .shadow(elevation = if (isSelected) 8.dp else 2.dp, shape = RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(backgroundColor)
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.height(78.dp)
        ) {
            Text(
                text = date.month,
                color = monthColor,
                style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                    fontSize = 12.sp
                )
            )

            Text(
                text = date.dayNumber,
                color = numberColor,
                style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            )

            Text(
                text = date.dayOfWeek,
                color = dayColor,
                style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                    fontSize = 12.sp
                )
            )
        }
    }
}

/**
 * Filter Chip Row Composable ("All", "To do", "In Progress", "Completed").
 */
@Composable
fun FilterChipRow(
    tabs: List<String>,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(tabs) { tab ->
            val isSelected = tab == selectedTab
            val backgroundColor = if (isSelected) Color(0xFF5E3BF6) else Color(0xFFF3F0FF)
            val textColor = if (isSelected) Color.White else Color(0xFF5E3BF6)

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(backgroundColor)
                    .clickable { onTabSelected(tab) }
                    .padding(horizontal = 22.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tab,
                    color = textColor,
                    style = AppTypes.type_Lexend_Deca_Semi_Bold_19px.copy(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

/**
 * Task Card Composable.
 */
@Composable
fun TaskCard(
    task: TaskItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Top Row: Category Label & Colored Icon Container
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = task.projectCategory,
                    color = AppColors.color_Color_Secondery,
                    style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                        fontSize = 12.sp
                    ),
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(task.iconBackgroundColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = task.iconRes),
                        contentDescription = task.projectCategory,
                        tint = task.iconTint,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Task Title
            Text(
                text = task.title,
                color = AppColors.color_Color_Black,
                style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                ),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Bottom Row: Time & Status Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_clock),
                        contentDescription = "Task time",
                        tint = Color(0xFF8B85C1),
                        modifier = Modifier.size(14.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = task.time,
                        color = Color(0xFF8B85C1),
                        style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }

                // Status Badge Pill
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(task.status.backgroundColor)
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = task.status.label,
                        color = task.status.textColor,
                        style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}
