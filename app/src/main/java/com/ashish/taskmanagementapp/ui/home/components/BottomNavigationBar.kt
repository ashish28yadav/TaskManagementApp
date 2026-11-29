package com.ashish.taskmanagementapp.ui.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ashish.taskmanagementapp.R
import com.ashish.taskmanagementapp.ui.home.NavTab
import com.ashish.taskmanagementapp.ui.theme.AppColors

/**
 * Figma-generated Bottom Navigation Group component using clean descriptive PNG icon assets.
 */
@Composable
fun Group5(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredWidth(width = 375.dp)
            .requiredHeight(height = 78.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.rectangle1035),
            contentDescription = "Rectangle 1035",
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 0.dp, y = 22.dp)
                .requiredWidth(width = 375.dp)
                .requiredHeight(height = 56.dp)
        )

        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 166.dp, y = 0.dp)
                .requiredSize(size = 44.dp)
                .clip(shape = CircleShape)
                .background(color = AppColors.color_Color_Primary)
                .shadow(elevation = 18.dp, shape = CircleShape)
        )

        Image(
            painter = painterResource(id = R.drawable.add),
            contentDescription = "vuesax/linear/add",
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 174.dp, y = 8.dp)
                .requiredSize(size = 28.dp)
        )

        Image(
            painter = painterResource(id = R.drawable.ic_nav_document),
            contentDescription = "vuesax/bulk/document-text",
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 253.dp, y = 38.dp)
                .size(24.dp)
        )

        Image(
            painter = painterResource(id = R.drawable.profile2user),
            contentDescription = "vuesax/bulk/profile-2user",
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 319.dp, y = 38.dp)
                .size(24.dp)
        )

        Image(
            painter = painterResource(id = R.drawable.ic_nav_calendar),
            contentDescription = "vuesax/bold/calendar",
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 99.dp, y = 38.dp)
                .size(24.dp)
        )

        Image(
            painter = painterResource(id = R.drawable.ic_nav_home),
            contentDescription = "vuesax/bulk/home",
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 32.dp, y = 38.dp)
                .size(24.dp)
        )
    }
}

@Preview(widthDp = 375, heightDp = 78)
@Composable
private fun Group5Preview() {
    Group5(Modifier)
}

/**
 * Responsive, interactive Bottom Navigation Bar Composable utilizing clean descriptive PNG icon assets.
 */
@Composable
fun BottomNavigationBar(
    selectedTab: NavTab,
    onTabSelected: (NavTab) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.BottomCenter
    ) {
        // Soft Shadow Glow for Floating Add Button
        Box(
            modifier = Modifier
                .offset(y = (-14).dp)
                .size(46.dp)
                .blur(radius = 16.dp)
                .background(AppColors.color_Color_Primary.copy(alpha = 0.45f), shape = CircleShape)
        )

        // Bottom Navigation Bar Container
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .shadow(elevation = 10.dp, shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .background(Color(0xFFF2EFFF))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Home Tab (ic_nav_home)
                NavItem(
                    iconRes = R.drawable.ic_nav_home,
                    isSelected = selectedTab == NavTab.HOME,
                    onClick = { onTabSelected(NavTab.HOME) }
                )

                // Calendar Tab (ic_nav_calendar)
                NavItem(
                    iconRes = R.drawable.ic_nav_calendar,
                    isSelected = selectedTab == NavTab.CALENDAR,
                    onClick = { onTabSelected(NavTab.CALENDAR) }
                )

                // Spacer for central floating Add button
                Box(modifier = Modifier.size(52.dp))

                // Documents Tab (ic_nav_document)
                NavItem(
                    iconRes = R.drawable.ic_nav_document,
                    isSelected = selectedTab == NavTab.DOCUMENTS,
                    onClick = { onTabSelected(NavTab.DOCUMENTS) }
                )

                // Profile Tab (profile2user)
                NavItem(
                    iconRes = R.drawable.profile2user,
                    isSelected = selectedTab == NavTab.PROFILE,
                    onClick = { onTabSelected(NavTab.PROFILE) }
                )
            }
        }

        // Central Floating Add Button Overlapping Navigation Bar
        Box(
            modifier = Modifier
                .offset(y = (-20).dp)
                .size(54.dp)
                .clip(CircleShape)
                .background(AppColors.color_Color_Primary)
                .clickable(onClick = onAddClick),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.add),
                contentDescription = "Add new task",
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
private fun NavItem(
    iconRes: Int,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(46.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size(28.dp)
        )
    }
}
