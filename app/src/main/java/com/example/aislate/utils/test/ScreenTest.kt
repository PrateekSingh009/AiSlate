package com.example.aislate.utils.test

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aislate.domain.model.AITool
import com.example.aislate.domain.model.GroupWithTools
import com.example.aislate.domain.model.ToolGroup
import com.example.aislate.presentation.screens.add.AddToolScreenContent
import com.example.aislate.presentation.screens.home.HomeScreenContent

@Preview(
    name = "HomeScreen - Light Theme",
    showBackground = true,
    showSystemUi = true
)
//@Preview(
//    name = "HomeScreen - Dark Theme",
//    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES,
//    showBackground = true,
//    showSystemUi = true
//)
@Composable
private fun AddToolPreview() {
   val groups = listOf<ToolGroup>(
        ToolGroup(id = 1, title = "Writing Tools"),
        ToolGroup(id = 1, title = "Image Generation"),
        ToolGroup(id = 1, title = "Something"),
    )
    AddToolScreenContent(
        groups,
        "Error",
        {},{}
    )
}


@Composable
private fun HomeScreenPreview() {
    // Fake data – simulate what viewModel.groups would provide
    val fakeGroups = listOf(
        GroupWithTools(
            group = ToolGroup(id = 1, title = "Writing Tools"),
            tools = listOf(
                AITool(
                    id = 1,
                    name = "ChatGPT",
                    website = "https://chat.openai.com",
                    iconUrl = null,
                    groupId = 1
                ),
                AITool(
                    id = 2,
                    name = "Claude",
                    website = "https://claude.ai",
                    iconUrl = null,
                    groupId = 1
                ),
                AITool(
                    id = 3,
                    name = "Gemini",
                    website = "https://gemini.google.com",
                    iconUrl = null,
                    groupId = 1
                ),
                AITool(
                    id = 4,
                    name = "Grok",
                    website = "https://grok.x.ai",
                    iconUrl = null,
                    groupId = 1
                ),
                AITool(
                    id = 5,
                    name = "Perplexity",
                    website = "https://perplexity.ai",
                    iconUrl = null,
                    groupId = 1
                )
            )
        ),
        GroupWithTools(
            group = ToolGroup(id = 2, title = "Image Generation"),
            tools = listOf(
                AITool(id = 6, name = "Midjourney", website = "https://midjourney.com", iconUrl = null, groupId = 2),
                AITool(id = 7, name = "DALL·E", website = "https://openai.com/dall-e", iconUrl = null, groupId = 2),
                AITool(id = 8, name = "Stable Diffusion", website = "https://stability.ai", iconUrl = null, groupId = 2)
            )
        ),
        GroupWithTools(
            group = ToolGroup(id = 3, title = "Coding Assistants"),
            tools = listOf(
                AITool(id = 9, name = "GitHub Copilot", website = "https://github.com/features/copilot", iconUrl = null, groupId = 3),
                AITool(id = 10, name = "Cursor", website = "https://cursor.sh", iconUrl = null, groupId = 3)
            )
        )
    )

    MaterialTheme {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Call your real HomeScreen but with fake data
            // We bypass the real ViewModel by calling the inner content directly
            // (assuming your HomeScreen has internal content composable)
            // If HomeScreen is very simple, you can inline the content here:

            // Option A: If HomeScreen is small → just copy-paste its content and replace viewModel
            // Option B: Better – extract inner content (recommended for bigger screens)

            HomeScreenContent(
                groups = fakeGroups,
                onGroupClick = { /* preview click does nothing */ },
                onAddClick = { /* preview FAB does nothing */ },
                onMenuClick = {}
            )
        }
    }
}
