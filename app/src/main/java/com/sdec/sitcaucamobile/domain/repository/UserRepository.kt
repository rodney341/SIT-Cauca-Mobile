package com.sdec.sitcaucamobile.domain.repository

import com.sdec.sitcaucamobile.domain.model.User

interface UserRepository {

    suspend fun login(
        usuario: String,
        password: String
    ): Result<User>

}