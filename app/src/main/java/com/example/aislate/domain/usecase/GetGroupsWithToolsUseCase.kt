package com.example.aislate.domain.usecase

import com.example.aislate.domain.model.GroupWithTools
import com.example.aislate.domain.repository.ToolRepository
import kotlinx.coroutines.flow.Flow

class GetGroupsWithToolsUseCase(private val repository: ToolRepository) {
    operator fun invoke(): Flow<List<GroupWithTools>> = repository.getAllGroupsWithTools()
}