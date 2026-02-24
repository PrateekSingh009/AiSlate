package com.example.aislate.domain.usecase

import com.example.aislate.domain.model.AITool
import com.example.aislate.domain.repository.ToolRepository
import kotlinx.coroutines.flow.Flow

class GetToolsInGroupUseCase(private val repository: ToolRepository) {
    operator fun invoke(groupId: Long): Flow<List<AITool>> = repository.getToolsByGroup(groupId)
}