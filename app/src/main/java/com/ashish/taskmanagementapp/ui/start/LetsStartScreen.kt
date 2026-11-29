package com.ashish.taskmanagementapp.ui.start

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashish.taskmanagementapp.R
import com.ashish.taskmanagementapp.ui.theme.AppColors
import com.ashish.taskmanagementapp.ui.theme.AppTypes
import com.ashish.taskmanagementapp.ui.theme.TaskManagementAppTheme

/**
 * Start Screen / Onboarding Landing Page for Task Management Application.
 * Features subtle, independent floating animations for all surrounding 3D elements
 * while keeping the central female hero image perfectly stationary.
 */
@Composable
fun LetsStartScreen(
    onStartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(color = Color.White)
            .verticalScroll(rememberScrollState()),
        contentAlignment = Alignment.TopCenter
    ) {
        val designWidth = 375.dp
        val designHeight = 812.dp

        // Responsive scaling factor based on screen width
        val scale = (maxWidth / designWidth).coerceAtLeast(1f)

        // --- SUBTLE FLOATING ANIMATIONS FOR SURROUNDING ELEMENTS ---
        val infiniteTransition = rememberInfiniteTransition(label = "floating_icons_transition")

        // Phase 1 floating offset (2400ms duration)
        val float1 by infiniteTransition.animateFloat(
            initialValue = -6f,
            targetValue = 6f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 2400, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "float1"
        )

        // Phase 2 staggered floating offset (2800ms duration)
        val float2 by infiniteTransition.animateFloat(
            initialValue = 6f,
            targetValue = -6f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 2800, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "float2"
        )

        Box(
            modifier = Modifier
                .width(maxWidth)
                .height(maxOf(maxHeight, designHeight * (maxWidth / designWidth)))
        ) {
            // --- 1. SOFT BACKGROUND GRADIENT BLUR DECORATIONS ---

            // Top Right Soft Yellow Glow
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 220.dp * scale, y = (-20).dp * scale)
                    .requiredSize(size = 140.dp * scale)
                    .clip(shape = CircleShape)
                    .blur(radius = 70.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFFFF9C4).copy(alpha = 0.7f),
                                Color(0xFFFFFDE7).copy(alpha = 0.2f),
                                Color.Transparent
                            )
                        )
                    )
            )

            // Top Left Soft Greenish Glow
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = (-40).dp * scale, y = 80.dp * scale)
                    .requiredSize(size = 150.dp * scale)
                    .clip(shape = CircleShape)
                    .blur(radius = 80.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFE8F5E9).copy(alpha = 0.8f),
                                Color(0xFFF1F8E9).copy(alpha = 0.2f),
                                Color.Transparent
                            )
                        )
                    )
            )

            // Middle Right Soft Bluish Glow
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 260.dp * scale, y = 200.dp * scale)
                    .requiredSize(size = 130.dp * scale)
                    .clip(shape = CircleShape)
                    .blur(radius = 70.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFE8EAF6).copy(alpha = 0.8f),
                                Color(0xFFE3F2FD).copy(alpha = 0.2f),
                                Color.Transparent
                            )
                        )
                    )
            )

            // Middle Left Soft Cyan Glow
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 30.dp * scale, y = 380.dp * scale)
                    .requiredSize(size = 120.dp * scale)
                    .clip(shape = CircleShape)
                    .blur(radius = 70.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFE0F7FA).copy(alpha = 0.6f),
                                Color(0xFFE0F2F1).copy(alpha = 0.2f),
                                Color.Transparent
                            )
                        )
                    )
            )

            // Bottom Right Soft Warm Glow
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 200.dp * scale, y = 720.dp * scale)
                    .requiredSize(size = 140.dp * scale)
                    .clip(shape = CircleShape)
                    .blur(radius = 70.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFFFF3E0).copy(alpha = 0.7f),
                                Color(0xFFFFF8E1).copy(alpha = 0.2f),
                                Color.Transparent
                            )
                        )
                    )
            )

            // --- 2. FLOATING SURROUNDING ILLUSTRATIONS & DECORATIVE ELEMENTS ---

            // Top Stopwatch Illustration (Floats gently)
            Image(
                painter = painterResource(id = R.drawable.bluestopwatchwithpinkarrow),
                contentDescription = "Blue stopwatch with pink arrow",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 100.dp * scale, y = 55.dp * scale + float1.dp)
                    .requiredWidth(width = 60.dp * scale)
                    .requiredHeight(height = 74.dp * scale)
            )

            // Small Blue Top Dot (Floats gently)
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 265.dp * scale, y = 70.dp * scale + float2.dp)
                    .requiredSize(size = 10.dp * scale)
                    .clip(shape = CircleShape)
                    .background(color = Color(0xFF92DEFF))
            )

            // Small Purple Top Dot (Floats gently)
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 210.dp * scale, y = 90.dp * scale + float1.dp)
                    .requiredSize(size = 6.dp * scale)
                    .clip(shape = CircleShape)
                    .background(color = Color(0xFFBE9FFF))
            )

            // Desk Calendar Illustration (Floats gently)
            Image(
                painter = painterResource(id = R.drawable.bluedeskcalendar),
                contentDescription = "Blue desk calendar",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 268.dp * scale, y = 130.dp * scale + float2.dp)
                    .requiredWidth(width = 48.dp * scale)
                    .requiredHeight(height = 42.dp * scale)
                    .rotate(degrees = -12.86f)
            )

            // --- STATIONARY CENTRAL HERO IMAGE (Female sitting with laptop & cup on floor) ---
            Image(
                painter = painterResource(id = R.drawable.female),
                contentDescription = "Female sitting on the floor with cup in hand and laptop on leg",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 108.dp * scale, y = 135.dp * scale) // STATIONARY: No floating offset applied!
                    .requiredWidth(width = 210.dp * scale)
                    .requiredHeight(height = 240.dp * scale)
            )

            // Pie Chart Illustration (Floats gently)
            Image(
                painter = painterResource(id = R.drawable.piechart),
                contentDescription = "Pie chart",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 75.dp * scale, y = 175.dp * scale + float1.dp)
                    .requiredSize(size = 40.dp * scale)
            )

            // Smartphone Notifications Stack (Floats gently)
            Image(
                painter = painterResource(id = R.drawable.multicoloredsmartphonenotifications),
                contentDescription = "Multicolored smartphone notifications",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 242.dp * scale, y = 220.dp * scale + float2.dp)
                    .requiredWidth(width = 90.dp * scale)
                    .requiredHeight(height = 62.dp * scale)
                    .rotate(degrees = -180f)
            )

            // Vase with Tulips & Glasses Illustration (Floats gently)
            Image(
                painter = painterResource(id = R.drawable.vasewithtulipsglassesandpencil),
                contentDescription = "Vase with tulips, glasses and pencil",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 70.dp * scale, y = 280.dp * scale + float2.dp)
                    .requiredWidth(width = 52.dp * scale)
                    .requiredHeight(height = 74.dp * scale)
            )

            // Pink Coffee Cup Illustration (Floats gently)
            Image(
                painter = painterResource(id = R.drawable.closeupofpinkcoffeecup),
                contentDescription = "Close up of pink coffee cup",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 55.dp * scale, y = 315.dp * scale + float1.dp)
                    .requiredWidth(width = 26.dp * scale)
                    .requiredHeight(height = 32.dp * scale)
                    .rotate(degrees = -180f)
            )

            // Additional Floating Decorative Accent Dots
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 295.dp * scale, y = 370.dp * scale + float1.dp)
                    .requiredSize(size = 6.dp * scale)
                    .clip(shape = CircleShape)
                    .background(color = Color(0xFF7FFCAA))
            )

            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 260.dp * scale, y = 390.dp * scale + float2.dp)
                    .requiredSize(size = 10.dp * scale)
                    .clip(shape = CircleShape)
                    .background(color = Color(0xFFEAED2A))
            )

            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 145.dp * scale, y = 400.dp * scale + float1.dp)
                    .requiredSize(size = 10.dp * scale)
                    .clip(shape = CircleShape)
                    .background(color = Color(0xFFFFD7E4))
            )

            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 185.dp * scale, y = 415.dp * scale + float2.dp)
                    .requiredSize(size = 6.dp * scale)
                    .clip(shape = CircleShape)
                    .background(color = Color(0xFFA4E7F9))
            )

            // --- 3. TEXT & CONTENT SECTION (CENTER ANCHORED) ---

            Column(
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(y = 510.dp * scale)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Main Heading Title
                Text(
                    text = "Task Management &\nTo-Do List",
                    color = AppColors.color_Color_Black,
                    textAlign = TextAlign.Center,
                    style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 32.sp
                    )
                )

                Spacer(modifier = Modifier.height(16.dp * scale))

                // Subtitle Description
                Text(
                    text = "This productive tool is designed to help\nyou better manage your task\nproject-wise conveniently!",
                    color = AppColors.color_Color_Secondery,
                    textAlign = TextAlign.Center,
                    style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                )

                Spacer(modifier = Modifier.height(42.dp * scale))

                // --- 4. PRIMARY CTA BUTTON WITH SHADOW GLOW ---

                Box(
                    contentAlignment = Alignment.Center
                ) {
                    // Soft Shadow Glow under Button
                    Box(
                        modifier = Modifier
                            .offset(y = 12.dp)
                            .width(290.dp * scale)
                            .height(28.dp)
                            .blur(radius = 24.dp)
                            .background(
                                color = AppColors.color_Color_Primary.copy(alpha = 0.4f),
                                shape = RoundedCornerShape(18.dp)
                            )
                    )

                    // Primary Button Container
                    Box(
                        modifier = Modifier
                            .width(331.dp * scale)
                            .height(56.dp)
                            .clip(shape = RoundedCornerShape(18.dp))
                            .background(color = AppColors.color_Color_Primary)
                            .clickable(
                                role = Role.Button,
                                onClick = onStartClick
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Let’s Start",
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            style = AppTypes.type_Lexend_Deca_Semi_Bold_19px.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )

                        Icon(
                            painter = painterResource(id = R.drawable.arrowleft),
                            contentDescription = "Proceed arrow",
                            tint = Color.White,
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .padding(end = 24.dp)
                                .rotate(degrees = 180f)
                        )
                    }
                }
            }
        }
    }
}

/**
 * Direct backwards-compatible composable signature matching Figma snippet.
 */
@Composable
fun LetsStart(
    modifier: Modifier = Modifier,
    onStartClick: () -> Unit = {}
) {
    LetsStartScreen(
        onStartClick = onStartClick,
        modifier = modifier
    )
}

@Preview(widthDp = 375, heightDp = 812, showBackground = true)
@Composable
private fun LetsStartPreview() {
    TaskManagementAppTheme {
        LetsStart()
    }
}
