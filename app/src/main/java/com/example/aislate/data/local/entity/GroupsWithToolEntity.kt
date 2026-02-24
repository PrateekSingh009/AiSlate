package com.example.aislate.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation

data class GroupWithToolsEntity(
    @Embedded val group: GroupEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "groupId"
    )
    val tools: List<ToolEntity>
)