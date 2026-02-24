package com.example.aislate.data.repository

import com.example.aislate.data.local.dao.ToolDao
import com.example.aislate.data.local.entity.GroupEntity
import com.example.aislate.data.mapper.toDomain
import com.example.aislate.data.mapper.toEntity
import com.example.aislate.domain.model.AITool
import com.example.aislate.domain.model.GroupWithTools
import com.example.aislate.domain.model.ToolGroup
import com.example.aislate.domain.repository.ToolRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlin.collections.map

class ToolRepositoryImpl @Inject constructor(
    private val dao: ToolDao
) : ToolRepository {

    override fun getAllGroupsWithTools(): Flow<List<GroupWithTools>> =
        dao.getAllGroupsWithTools().map { list -> list.map { it.toDomain() } }

    override fun getToolsByGroup(groupId: Long): Flow<List<AITool>> =
        dao.getToolsByGroup(groupId).map { it.map { entity -> entity.toDomain() } }

    override suspend fun insertGroup(group: ToolGroup): Long =
        dao.insertGroup(group.toEntity())

    override suspend fun insertTool(tool: AITool): Long =
        dao.insertTool(tool.toEntity())

    override fun getGroupById(groupId: Long): Flow<ToolGroup?> =
        dao.getGroupById(groupId).map { it?.toDomain() }
}