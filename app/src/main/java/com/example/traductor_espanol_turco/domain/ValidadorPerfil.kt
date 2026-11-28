package com.example.traductor_espanol_turco.domain

import com.example.traductor_espanol_turco.model.ErrorPerfil

data class ResultadoValidacionPerfil(
    val errorNombre: ErrorPerfil? = null,
    val errorCorreo: ErrorPerfil? = null
) {
    val esValido: Boolean
        get() = errorNombre == null && errorCorreo == null
}

object ValidadorPerfil {
    private val formatoCorreo =
        Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun validar(
        nombre: String,
        correo: String
    ): ResultadoValidacionPerfil {
        val nombreLimpio = nombre.trim()
        val correoLimpio = correo.trim()

        val errorNombre = when {
            nombreLimpio.isEmpty() -> ErrorPerfil.NOMBRE_OBLIGATORIO
            nombreLimpio.length < 2 -> ErrorPerfil.NOMBRE_CORTO
            else -> null
        }

        val errorCorreo = when {
            correoLimpio.isEmpty() -> ErrorPerfil.CORREO_OBLIGATORIO
            !formatoCorreo.matches(correoLimpio) -> ErrorPerfil.CORREO_INVALIDO
            else -> null
        }

        return ResultadoValidacionPerfil(
            errorNombre = errorNombre,
            errorCorreo = errorCorreo
        )
    }
}
