package com.example.inventoryhub.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.inventoryhub.core.database.dao.UserDao
import com.example.inventoryhub.core.database.entity.UserEntity

@Database(entities = [UserEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}