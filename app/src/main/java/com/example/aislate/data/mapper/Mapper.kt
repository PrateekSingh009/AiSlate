package com.example.aislate.data.mapper

import com.example.aislate.data.local.entity.GroupEntity
import com.example.aislate.data.local.entity.GroupWithToolsEntity
import com.example.aislate.data.local.entity.ToolEntity
import com.example.aislate.domain.model.AITool
import com.example.aislate.domain.model.GroupWithTools
import com.example.aislate.domain.model.ToolGroup

fun ToolEntity.toDomain() = AITool(id, name, website, iconUrl, groupId)
fun AITool.toEntity() = ToolEntity(id, name, website, iconUrl, groupId)

fun GroupEntity.toDomain() = ToolGroup(id, title)
fun ToolGroup.toEntity() = GroupEntity(id, title)

fun GroupWithToolsEntity.toDomain() = GroupWithTools(
    group = group.toDomain(),
    tools = tools.map { it.toDomain() }.sortedByDescending { it.id }
)