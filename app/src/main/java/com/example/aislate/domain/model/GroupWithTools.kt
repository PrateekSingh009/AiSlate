package com.example.aislate.domain.model

data class GroupWithTools(
    val group: ToolGroup,
    val tools: List<AITool>
)