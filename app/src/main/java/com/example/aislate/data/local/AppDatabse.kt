package com.example.aislate.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.aislate.data.local.dao.ToolDao
import com.example.aislate.data.local.entity.GroupEntity
import com.example.aislate.data.local.entity.ToolEntity

@Database(entities = [GroupEntity::class, ToolEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun toolDao(): ToolDao
}