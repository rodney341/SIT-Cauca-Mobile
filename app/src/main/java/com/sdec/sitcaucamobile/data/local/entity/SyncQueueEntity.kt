package com.sdec.sitcaucamobile.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sync_queue")
data class SyncQueueEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val tabla: String,

    val accion: String,

    val json: String,

    val estado: String,

    val fecha: Long

)
