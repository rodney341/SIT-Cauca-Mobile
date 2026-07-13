package com.sdec.sitcaucamobile.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sdec.sitcaucamobile.data.local.entity.UserEntity

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: UserEntity)

    @Query("SELECT * FROM users WHERE usuario=:usuario LIMIT 1")
    suspend fun getUser(usuario: String): UserEntity?

    @Query("SELECT * FROM users")
    suspend fun getAll(): List<UserEntity>

    @Query("DELETE FROM users")
    suspend fun deleteAll()

    @Query("SELECT * FROM users WHERE usuario = :usuario AND password = :password LIMIT 1")
    suspend fun login(
        usuario: String,
        password: String
    ): UserEntity?

}