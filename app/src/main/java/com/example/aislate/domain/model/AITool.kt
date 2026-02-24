package com.example.aislate.domain.model

data class AITool(
    val id: Long = 0,
    val name: String,
    val website: String,
    val iconUrl: String? = null,
    val groupId: Long
)