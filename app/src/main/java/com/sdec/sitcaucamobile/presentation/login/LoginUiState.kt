package com.sdec.sitcaucamobile.presentation.login

data class LoginUiState(

    val usuario: String = "",

    val password: String = "",

    val loading: Boolean = false,

    val error: String? = null,

    val success: Boolean = false

)