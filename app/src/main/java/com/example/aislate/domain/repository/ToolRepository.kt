package com.example.aislate.domain.repository

import com.example.aislate.domain.model.AITool
import com.example.aislate.domain.model.GroupWithTools
import com.example.aislate.domain.model.ToolGroup
import kotlinx.coroutines.flow.Flow

interface ToolRepository {
    fun getAllGroupsWithTools(): Flow<List<GroupWithTools>>
    fun getToolsByGroup(groupId: Long): Flow<List<AITool>>
    suspend fun insertGroup(group: ToolGroup): Long
    suspend fun insertTool(tool: AITool): Long

    fun getGroupById(groupId: Long): Flow<ToolGroup?>
}