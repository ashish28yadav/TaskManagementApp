package com.ashish.taskmanagementapp.ui.project.components

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashish.taskmanagementapp.R
import com.ashish.taskmanagementapp.ui.theme.AppColors
import com.ashish.taskmanagementapp.ui.theme.AppTypes

/**
 * Top Bar Composable for Add Project Screen.
 */
@Composable
fun AddProjectTopAppBar(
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

        // Title: "Add Project"
        Text(
            text = "Add Project",
            color = AppColors.color_Color_Black,
            style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f)
        )

        // Notification Bell Icon with Purple Dot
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
 * Task Group Dropdown Field Composable.
 */
@Composable
fun TaskGroupDropdownField(
    selectedGroup: String,
    iconRes: Int,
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
            // Icon in colored container
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFFFFEAEF)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = "Task Group",
                    tint = Color(0xFFFF527B),
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Label & Value
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Task Group",
                    color = AppColors.color_Color_Secondery,
                    style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                        fontSize = 11.sp
                    )
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = selectedGroup,
                    color = AppColors.color_Color_Black,
                    style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            // Dropdown Arrow
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_drop_down),
                contentDescription = "Dropdown menu",
                tint = AppColors.color_Color_Black,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

/**
 * Project Name Input Field Composable.
 */
@Composable
fun ProjectNameInputField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        Column {
            Text(
                text = "Project Name",
                color = AppColors.color_Color_Secondery,
                style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                    fontSize = 11.sp
                )
            )

            Spacer(modifier = Modifier.height(4.dp))

            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = TextStyle(
                    color = AppColors.color_Color_Black,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = AppTypes.type_Lexend_Deca_Semi_Bold_24px.fontFamily
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

/**
 * Description Multi-line Input Field Composable.
 */
@Composable
fun DescriptionInputField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(130.dp)
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        Column {
            Text(
                text = "Description",
                color = AppColors.color_Color_Secondery,
                style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                    fontSize = 11.sp
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = TextStyle(
                    color = AppColors.color_Color_Black,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    fontFamily = AppTypes.type_Lexend_Deca_Regular_14px.fontFamily
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

/**
 * Date Picker Field Composable (Start Date / End Date).
 */
@Composable
fun DatePickerField(
    label: String,
    dateValue: String,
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
            // Purple Calendar Icon
            Icon(
                painter = painterResource(id = R.drawable.calendar),
                contentDescription = label,
                tint = Color(0xFF5E3BF6),
                modifier = Modifier.size(22.dp)
            )

            Spacer(modifier = Modifier.width(14.dp))

            // Label & Date Value
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = label,
                    color = AppColors.color_Color_Secondery,
                    style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                        fontSize = 11.sp
                    )
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = dateValue,
                    color = AppColors.color_Color_Black,
                    style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            // Dropdown Arrow
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_drop_down),
                contentDescription = "Select date",
                tint = AppColors.color_Color_Black,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

/**
 * Project Logo Branding Field Composable.
 */
@Composable
fun ProjectLogoField(
    logoRes: Int,
    onChangeLogoClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Project Logo Badge
            Image(
                painter = painterResource(id = logoRes),
                contentDescription = "Project Logo",
                modifier = Modifier.size(44.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            // Change Logo Button
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFFF0EBFD))
                    .clickable(
                        role = Role.Button,
                        onClick = onChangeLogoClick
                    )
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Change Logo",
                    color = Color(0xFF5E3BF6),
                    style = AppTypes.type_Lexend_Deca_Semi_Bold_19px.copy(
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}
