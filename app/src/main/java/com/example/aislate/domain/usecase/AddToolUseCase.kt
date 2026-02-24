package com.example.aislate.domain.usecase

import com.example.aislate.domain.model.AITool
import com.example.aislate.domain.model.ToolGroup
import com.example.aislate.domain.repository.ToolRepository

class AddToolUseCase(private val repository: ToolRepository) {
    suspend operator fun invoke(
        name: String,
        website: String,
        groupId: Long?,
        newGroupName: String?
    ): Result<Long> = runCatching {
        require(name.isNotBlank()) { "Name required" }
        require(website.isNotBlank() && website.startsWith("http")) { "Valid URL required" }

        val finalGroupId = if (groupId != null) {
            groupId
        } else {
            require(!newGroupName.isNullOrBlank()) { "Group required" }
            val newGroup = ToolGroup(title = newGroupName.trim())
            repository.insertGroup(newGroup)
        }

        val tool = AITool(
            name = name.trim(),
            website = website.trim(),
            iconUrl = "https://www.google.com/s2/favicons?domain=${
                website.removePrefix("https://").removePrefix("http://").removeSuffix("/")
            }&sz=64",  // simple favicon
            groupId = finalGroupId
        )

        repository.insertTool(tool)
    }
}