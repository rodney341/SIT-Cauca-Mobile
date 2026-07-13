package com.sdec.sitcaucamobile.domain.usecase

import com.sdec.sitcaucamobile.domain.repository.UserRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: UserRepository
) {

    suspend operator fun invoke(
        usuario: String,
        password: String
    ) = repository.login(usuario, password)

}