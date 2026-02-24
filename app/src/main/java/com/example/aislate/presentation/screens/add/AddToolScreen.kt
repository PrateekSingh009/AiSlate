package com.example.aislate.presentation.screens.add

import android.widget.Toast
import androidx.compose.ui.Alignment
import com.example.aislate.domain.model.ToolGroup
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.aislate.R
import com.example.aislate.domain.model.GroupWithTools
import com.example.aislate.ui.theme.cantera_one_fontfamily
import com.example.aislate.ui.theme.tilt_neon_fontfamily
import com.example.aislate.ui.theme.zen_antique_fontfamily

private lateinit var viewModel: AddToolViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddToolScreen(
    addToolViewModel: AddToolViewModel = hiltViewModel(),
    onSuccess: () -> Unit,
    onBackClick: () -> Unit,
) {
    viewModel = addToolViewModel
    val groups by viewModel.groups.collectAsState()
    val error by viewModel.error.collectAsState()

    AddToolScreenContent(groups, error, onSuccess, onBackClick)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddToolScreenContent(
    groups: List<ToolGroup>,
    error: String?,
    onSuccess: () -> Unit,
    onBackClick: () -> Unit
) {

    var name by remember { mutableStateOf("") }
    var website by remember { mutableStateOf("") }
    var selectedGroup by remember { mutableStateOf<ToolGroup?>(groups.firstOrNull()) }
    var newGroupName by remember { mutableStateOf("") }
    var useNewGroup by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Add AI Tool",
                        style = MaterialTheme.typography.titleLarge,
                        fontFamily = cantera_one_fontfamily
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(text = "Tool Name", fontFamily = tilt_neon_fontfamily) },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = TextStyle(fontFamily = tilt_neon_fontfamily)
                )
            }

            item {
                OutlinedTextField(
                    value = website,
                    onValueChange = { website = it },
                    label = { Text(text = "Website URL[](https://...)",fontFamily = tilt_neon_fontfamily) },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = TextStyle(fontFamily = tilt_neon_fontfamily)
                )
            }

            item {
                Text("Select Group", style = MaterialTheme.typography.titleMedium,fontFamily = tilt_neon_fontfamily)
            }
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RadioButton(
                        selected = !useNewGroup,
                        onClick = { useNewGroup = false }
                    )
                    Text(text = "Add to Existing Group",fontFamily = tilt_neon_fontfamily)
                }
            }

            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RadioButton(
                        selected = useNewGroup,
                        onClick = { useNewGroup = true }
                    )
                    Text(text = "Create New Group",fontFamily = tilt_neon_fontfamily)
                }
            }

            if (!useNewGroup) {
                item {
                    Spacer(modifier = Modifier.height(8.dp))

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        OutlinedTextField(
                            readOnly = true,
                            value = selectedGroup?.title ?: "Select a group",
                            textStyle = TextStyle(fontFamily = tilt_neon_fontfamily),
                            onValueChange = { /* read-only */ },
                            label = { Text(text = "Group",fontFamily = tilt_neon_fontfamily) },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor()
                        )

                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            groups.forEach { group ->
                                DropdownMenuItem(
                                    text = { Text(text = group.title,fontFamily = tilt_neon_fontfamily) },
                                    onClick = {
                                        selectedGroup = group
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }

            if (useNewGroup) {
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newGroupName,
                        onValueChange = { newGroupName = it },
                        label = { Text(text = "New Group Name" ,fontFamily = tilt_neon_fontfamily)},
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
            }

            item {
                Row() {
                    Button(
                        shape = RoundedCornerShape(12.dp,0.dp,0.dp,12.dp),
                        onClick = onBackClick,
                        modifier = Modifier.fillMaxWidth().weight(1f)
                    ) {
                        Text(text = "Cancel", fontFamily = zen_antique_fontfamily)
                    }
                    Spacer(modifier = Modifier.width(2.dp))
                    Button(
                        shape = RoundedCornerShape(0.dp,12.dp,12.dp,0.dp),
                        onClick = {
                            viewModel.addTool(
                                name = name,
                                website = website,
                                groupId = if (useNewGroup) null else selectedGroup?.id,
                                newGroupName = if (useNewGroup) newGroupName else null,
                                onSuccess = onSuccess
                            )
                        },
                        enabled = name.isNotBlank() && website.isNotBlank(),
                        modifier = Modifier.fillMaxWidth().weight(1f),
                    ) {
                        Text(text = "Save Tool", fontFamily = zen_antique_fontfamily)
                    }
                }

            }

            if (error != null) {
                item {
                    Toast.makeText(LocalContext.current, error, Toast.LENGTH_SHORT).show()
                }
            }

        }

    }
}
