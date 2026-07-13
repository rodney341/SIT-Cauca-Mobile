package com.sdec.sitcaucamobile.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sdec.sitcaucamobile.data.local.dao.UserDao
import com.sdec.sitcaucamobile.data.local.entity.RoleEntity
import com.sdec.sitcaucamobile.data.local.entity.SyncQueueEntity
import com.sdec.sitcaucamobile.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        RoleEntity::class,
        SyncQueueEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

}