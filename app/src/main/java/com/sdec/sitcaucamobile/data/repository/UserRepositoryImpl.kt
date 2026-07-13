package com.sdec.sitcaucamobile.data.repository

import com.sdec.sitcaucamobile.data.local.dao.UserDao
import com.sdec.sitcaucamobile.domain.model.User
import com.sdec.sitcaucamobile.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {

    override suspend fun login(
        usuario: String,
        password: String
    ): Result<User> {

        val entity = userDao.login(usuario, password)

        return if (entity != null) {

            Result.success(
                User(
                    id = entity.id,
                    nombre = entity.nombre,
                    usuario = entity.usuario,
                    rol = entity.rol,
                    activo = entity.activo
                )
            )

        } else {

            Result.failure(Exception("Usuario o contraseña incorrectos"))

        }

    }

}