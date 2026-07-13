package com.sdec.sitcaucamobile.data.local.entity
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val nombre: String,

    val usuario: String,

    val password: String,

    val rol: String,

    val activo: Boolean

)