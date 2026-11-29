package com.ashish.taskmanagementapp.ui.project.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.ashish.taskmanagementapp.R
import com.ashish.taskmanagementapp.ui.theme.AppColors
import com.ashish.taskmanagementapp.ui.theme.AppTypes

/**
 * Success Dialog Overlay displayed after a project is created successfully.
 */
@Composable
fun ProjectCreatedSuccessDialog(
    projectName: String,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Color.White)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Success Checkmark Icon
                Image(
                    painter = painterResource(id = R.drawable.ic_success_check),
                    contentDescription = "Success checkmark",
                    modifier = Modifier.size(72.dp)
                )

                Spacer(modifier = Modifier.height(18.dp))

                // Title
                Text(
                    text = "Project Created!",
                    color = AppColors.color_Color_Black,
                    style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Description message
                Text(
                    text = "'$projectName' has been added to your dashboard successfully.",
                    color = AppColors.color_Color_Secondery,
                    style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Go to Dashboard Button
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(AppColors.color_Color_Primary)
                        .clickable(
                            role = Role.Button,
                            onClick = onDismiss
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Go to Dashboard",
                        color = Color.White,
                        style = AppTypes.type_Lexend_Deca_Semi_Bold_19px.copy(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}
