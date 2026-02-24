package com.example.aislate.presentation.screens.home

import android.net.Uri
import com.example.aislate.R
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.aislate.domain.model.AITool
import com.example.aislate.domain.model.GroupWithTools
import com.example.aislate.ui.theme.bungee_fontfamily
import com.example.aislate.ui.theme.lato_fontfamily
import com.example.aislate.ui.theme.schibsted_grotesk_semibold_fontfamily


@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onGroupClick: (Long) -> Unit,
    onAddClick: () -> Unit,
    onMenuClick: () -> Unit = {}
) {
    val groups = viewModel.groups.collectAsState().value

    HomeScreenContent(
        groups = groups,
        onGroupClick = onGroupClick,
        onAddClick = onAddClick,
        onMenuClick = onMenuClick
    )

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreenContent(
    groups: List<GroupWithTools>,
    onGroupClick: (Long) -> Unit,
    onAddClick: () -> Unit,
    onMenuClick: () -> Unit = {}
) {
    Scaffold(
        modifier = Modifier
            .safeDrawingPadding()
            .fillMaxSize(),
        containerColor = Color(0xFFE5E6F2),
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(
                        RoundedCornerShape(
                            topStart = 0.dp,
                            topEnd = 0.dp,
                            bottomStart = 20.dp,
                            bottomEnd = 20.dp
                        )
                    ),
                title = {
                    Text(
                        text = "AI SLATE",
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                        fontFamily = bungee_fontfamily,
                        fontSize = 24.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onMenuClick) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onAddClick) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add new AI tool",
                            Modifier.background(
                                Color(0xFFE5E6F2),
                                RoundedCornerShape(8.dp)
                            ).padding(2.dp),
                            tint = Color(0xFF055493)

                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFFFFFFF),
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(groups) { group ->
                GroupCard(
                    group = group,
                    onGroupClick = { onGroupClick(group.group.id) }
                )
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun GroupCard(
    group: GroupWithTools,
    onGroupClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onGroupClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFFF)
        )
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,

            ) {
                Text(
                    text = group.group.title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(12.dp,0.dp,0.dp,0.dp),
                    fontFamily = schibsted_grotesk_semibold_fontfamily
                )
                IconButton(onClick = onGroupClick) {
                    Icon(painter = painterResource(id = R.drawable.ic_arrow_fwd), contentDescription = "View all")
                }
            }

//            Spacer(Modifier.height(4.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.height(128.dp),
                contentPadding = PaddingValues(0.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(group.tools.take(3)) { tool ->
                    ToolItem(tool)
                }
            }
        }
    }
}

@Composable
fun ToolItem(tool: AITool) {
    val context = LocalContext.current

    ElevatedCard(
        modifier = Modifier
            .size(width = 100.dp, height = 120.dp)
            .padding(8.dp)
            .clickable {
                context.startActivity(
                        android.content.Intent(
                            android.content.Intent.ACTION_VIEW,
                            Uri.parse(tool.website)
                        )
                    )
            },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .weight(2f)
                    .fillMaxWidth()
                    .background(Color(0xFFE5E6F2)),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = tool.iconUrl
                        ?: "https://www.google.com/s2/favicons?domain=${tool.website.removePrefix("https://").removePrefix("http://")}&sz=128",
                    contentDescription = tool.name,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .padding(4.dp),
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(id = android.R.drawable.ic_menu_gallery),
                    error = painterResource(id = android.R.drawable.ic_menu_report_image)
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tool.name,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(horizontal = 8.dp),
                    fontFamily = lato_fontfamily
                )
            }
        }
    }
}