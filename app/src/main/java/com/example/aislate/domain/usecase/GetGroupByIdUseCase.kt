package com.example.aislate.domain.usecase

import com.example.aislate.domain.model.ToolGroup
import com.example.aislate.domain.repository.ToolRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class GetGroupByIdUseCase @Inject constructor(
    private val repository: ToolRepository
) {
    operator fun invoke(groupId: Long): Flow<ToolGroup?> =
        repository.getGroupById(groupId)
}