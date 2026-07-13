package com.sdec.sitcaucamobile.domain.model

data class User(
    val id: Long,
    val nombre: String,
    val usuario: String,
    val rol: String,
    val activo: Boolean
)