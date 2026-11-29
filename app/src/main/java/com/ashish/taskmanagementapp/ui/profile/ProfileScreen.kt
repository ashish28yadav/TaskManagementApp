package com.ashish.taskmanagementapp.ui.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashish.taskmanagementapp.R
import com.ashish.taskmanagementapp.ui.home.NavTab
import com.ashish.taskmanagementapp.ui.home.UserProfile
import com.ashish.taskmanagementapp.ui.home.components.BottomNavigationBar
import com.ashish.taskmanagementapp.ui.theme.AppColors
import com.ashish.taskmanagementapp.ui.theme.AppTypes
import com.ashish.taskmanagementapp.ui.theme.TaskManagementAppTheme

/**
 * Profile & Settings Screen Composable matching the application theme.
 */
@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    userProfile: UserProfile = UserProfile(),
    onBackClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onAddClick: () -> Unit = {},
    onTabSelected: (NavTab) -> Unit = {}
) {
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

        // Screen Scrollable Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 84.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // 1. Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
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

                Text(
                    text = "My Profile",
                    color = AppColors.color_Color_Black,
                    style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )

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

            Spacer(modifier = Modifier.height(12.dp))

            // 2. Hero Profile Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .shadow(elevation = 2.dp, shape = RoundedCornerShape(20.dp))
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .padding(20.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Profile Image
                    Image(
                        painter = painterResource(id = userProfile.profileImageRes),
                        contentDescription = "Profile Avatar",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = userProfile.name,
                        color = AppColors.color_Color_Black,
                        style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "Senior UI/UX Designer • livia.vaccaro@auspify.com",
                        color = AppColors.color_Color_Secondery,
                        style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                            fontSize = 12.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Stats Row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFFF3F0FF))
                            .padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        ProfileStatItem(number = "24", label = "Completed")
                        ProfileStatItem(number = "6", label = "Active Projects")
                        ProfileStatItem(number = "85%", label = "Score")
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 3. Settings Options Container
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ProfileOptionCard(title = "Account Settings", subtitle = "Edit profile details and credentials")
                ProfileOptionCard(title = "Task Preferences", subtitle = "Configure default task group and priority")
                ProfileOptionCard(title = "Notifications & Reminders", subtitle = "Manage push notifications and alerts")
                ProfileOptionCard(title = "App Theme", subtitle = "Light / Dark theme mode settings")
                ProfileOptionCard(title = "Help & Support Center", subtitle = "FAQs, contact support, app version")
            }
        }

        // 4. Bottom Navigation Bar
        BottomNavigationBar(
            selectedTab = NavTab.PROFILE,
            onTabSelected = onTabSelected,
            onAddClick = onAddClick,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun ProfileStatItem(
    number: String,
    label: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = number,
            color = Color(0xFF5E3BF6),
            style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = label,
            color = AppColors.color_Color_Secondery,
            style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                fontSize = 11.sp
            )
        )
    }
}

@Composable
private fun ProfileOptionCard(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .clickable { /* Handle option click */ }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = AppColors.color_Color_Black,
                    style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = subtitle,
                    color = AppColors.color_Color_Secondery,
                    style = AppTypes.type_Lexend_Deca_Regular_14px.copy(fontSize = 12.sp)
                )
            }

            Icon(
                painter = painterResource(id = R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = Color(0xFF7C7D8B),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 375, heightDp = 812)
@Composable
private fun ProfileScreenPreview() {
    TaskManagementAppTheme {
        ProfileScreen()
    }
}
