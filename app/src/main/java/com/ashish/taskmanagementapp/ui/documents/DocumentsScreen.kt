package com.ashish.taskmanagementapp.ui.documents

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashish.taskmanagementapp.R
import com.ashish.taskmanagementapp.ui.home.NavTab
import com.ashish.taskmanagementapp.ui.home.components.BottomNavigationBar
import com.ashish.taskmanagementapp.ui.theme.AppColors
import com.ashish.taskmanagementapp.ui.theme.AppTypes
import com.ashish.taskmanagementapp.ui.theme.TaskManagementAppTheme

data class DocumentItem(
    val id: String,
    val title: String,
    val projectCategory: String,
    val fileSize: String,
    val dateUpdated: String,
    val iconRes: Int,
    val iconTint: Color,
    val iconBackgroundColor: Color
)

object DocumentSampleData {
    val sampleDocuments = listOf(
        DocumentItem(
            id = "doc1",
            title = "Grocery App Design System.pdf",
            projectCategory = "Office Project",
            fileSize = "4.8 MB",
            dateUpdated = "Updated 2 hrs ago",
            iconRes = R.drawable.ic_file_pdf,
            iconTint = Color(0xFFFF527B),
            iconBackgroundColor = Color(0xFFFFEAEF)
        ),
        DocumentItem(
            id = "doc2",
            title = "Uber Eats Wireframe.fig",
            projectCategory = "Personal Project",
            fileSize = "14.2 MB",
            dateUpdated = "Updated Yesterday",
            iconRes = R.drawable.user_octagon,
            iconTint = Color(0xFF6C38FF),
            iconBackgroundColor = Color(0xFFEAE5FF)
        ),
        DocumentItem(
            id = "doc3",
            title = "Design Sprint Pitch Deck.pptx",
            projectCategory = "Daily Study",
            fileSize = "9.5 MB",
            dateUpdated = "Updated May 20",
            iconRes = R.drawable.briefcase,
            iconTint = Color(0xFFFF8A00),
            iconBackgroundColor = Color(0xFFFFE8D6)
        ),
        DocumentItem(
            id = "doc4",
            title = "App Requirements Spec.docx",
            projectCategory = "Office Project",
            fileSize = "1.6 MB",
            dateUpdated = "Updated May 18",
            iconRes = R.drawable.ic_file_pdf,
            iconTint = Color(0xFF007AFF),
            iconBackgroundColor = Color(0xFFE8F4FE)
        )
    )
}

/**
 * Documents Screen Composable matching the application theme.
 */
@Composable
fun DocumentsScreen(
    modifier: Modifier = Modifier,
    documents: List<DocumentItem> = DocumentSampleData.sampleDocuments,
    onBackClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onAddClick: () -> Unit = {},
    onTabSelected: (NavTab) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }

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

        // Middle Right Soft Warm Yellow Glow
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

        // Screen Content Column
        Column(
            modifier = Modifier.fillMaxSize()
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
                    text = "Documents & Files",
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

            // 2. Search Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White)
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_search),
                        contentDescription = "Search documents",
                        tint = Color(0xFF7C7D8B),
                        modifier = Modifier.size(20.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = if (searchQuery.isEmpty()) "Search project files, briefs..." else searchQuery,
                        color = Color(0xFF7C7D8B),
                        style = AppTypes.type_Lexend_Deca_Regular_14px.copy(fontSize = 14.sp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 3. Recent Files Section Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recent Files",
                    color = AppColors.color_Color_Black,
                    style = AppTypes.type_Lexend_Deca_Semi_Bold_24px.copy(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                )

                Spacer(modifier = Modifier.width(8.dp))

                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFF0EBFD)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = documents.size.toString(),
                        color = Color(0xFF5E3BF6),
                        style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4. Documents List
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 84.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(documents) { doc ->
                    DocumentCard(doc = doc)
                }
            }
        }

        // 5. Bottom Navigation Bar
        BottomNavigationBar(
            selectedTab = NavTab.DOCUMENTS,
            onTabSelected = onTabSelected,
            onAddClick = onAddClick,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
fun DocumentCard(
    doc: DocumentItem,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // File Icon Container
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(doc.iconBackgroundColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = doc.iconRes),
                    contentDescription = doc.title,
                    tint = doc.iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Title & File Details
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = doc.title,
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
                    text = "${doc.projectCategory} • ${doc.fileSize}",
                    color = AppColors.color_Color_Secondery,
                    style = AppTypes.type_Lexend_Deca_Regular_14px.copy(fontSize = 12.sp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Date Badge
            Text(
                text = doc.dateUpdated,
                color = Color(0xFF8B85C1),
                style = AppTypes.type_Lexend_Deca_Regular_14px.copy(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 375, heightDp = 812)
@Composable
private fun DocumentsScreenPreview() {
    TaskManagementAppTheme {
        DocumentsScreen()
    }
}
