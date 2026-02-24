package com.example.aislate.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.aislate.data.local.entity.GroupEntity
import com.example.aislate.data.local.entity.GroupWithToolsEntity
import com.example.aislate.data.local.entity.ToolEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ToolDao {

    @Transaction
    @Query("SELECT * FROM groups")
    fun getAllGroupsWithTools(): Flow<List<GroupWithToolsEntity>>

    @Query("SELECT * FROM tools WHERE groupId = :groupId ORDER BY id DESC")
    fun getToolsByGroup(groupId: Long): Flow<List<ToolEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGroup(group: GroupEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTool(tool: ToolEntity): Long

    @Query("SELECT * FROM groups WHERE id = :groupId LIMIT 1")
    fun getGroupById(groupId: Long): Flow<GroupEntity?>
}


