package com.ashish.taskmanagementapp.ui.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashish.taskmanagementapp.R
import com.ashish.taskmanagementapp.ui.home.UserProfile
import com.ashish.taskmanagementapp.ui.theme.AppColors
import com.ashish.taskmanagementapp.ui.theme.AppTypes

/**
 * Top Profile Section Composable rendering notification bell icon (R.drawable.notification)
 * with purple indicator dot in top right corner, and Livia Vaccaro circular profile picture.
 */
@Composable
fun ProfileHeader(
    userProfile: UserProfile,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Livia Vaccaro Avatar Photo
        Image(
            painter = painterResource(id = userProfile.profileImageRes),
            contentDescription = "User profile picture",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.width(14.dp))

        // Greeting & User Name
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = userProfile.greeting,
                color = AppColors.color_Color_Secondery,
                style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                    fontSize = 13.sp
                )
            )

            Text(
                text = userProfile.name,
                color = AppColors.color_Color_Black,
                style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }

        // Notification Bell Icon with Purple Indicator Dot in Top Right
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .clickable(onClick = onNotificationClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.notification),
                contentDescription = "Notifications",
                tint = AppColors.color_Color_Black,
                modifier = Modifier.size(24.dp)
            )

            if (userProfile.hasNotifications) {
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
}
