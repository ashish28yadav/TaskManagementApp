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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashish.taskmanagementapp.R
import com.ashish.taskmanagementapp.ui.theme.AppTypes

/**
 * Productivity Summary Card Composable matching target design image.
 * Features vibrant purple background (#5E3BF6), rounded corners, translucent 3-dot menu pill,
 * circular 85% progress indicator, and white View Task button.
 */
@Composable
fun ProductivitySummaryCard(
    onViewTaskClick: () -> Unit,
    modifier: Modifier = Modifier,
    progress: Float = 0.85f
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(color = Color(0xFF5E3BF6))
            .padding(20.dp)
    ) {
        Column {
            // Top Right Translucent 3-dot Menu Pill
            Box(
                modifier = Modifier
                    .align(Alignment.End)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.25f))
                    .clickable { /* Menu options */ }
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.more),
                    contentDescription = "Options menu",
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left Column: Text & View Task Button
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Your today's task\nalmost done!",
                        color = Color.White,
                        style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 22.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // White "View Task" Button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White)
                            .clickable(
                                role = Role.Button,
                                onClick = onViewTaskClick
                            )
                            .padding(horizontal = 20.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "View Task",
                            color = Color(0xFF5E3BF6),
                            style = AppTypes.type_Lexend_Deca_Semi_Bold_19px.copy(
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Right Column: Circular Progress Indicator
                CustomCircularProgressIndicator(
                    progress = progress,
                    size = 72.dp,
                    strokeWidth = 7.dp,
                    progressColor = Color.White,
                    trackColor = Color.White.copy(alpha = 0.3f),
                    showText = true,
                    textColor = Color.White,
                    textStyle = AppTypes.type_Lexend_Deca_Semi_Bold_19px.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}
