package com.example.traductor_espanol_turco.model

data class PerfilUiState(
    val nombre: String = "",
    val correo: String = "",
    val errorNombre: ErrorPerfil? = null,
    val errorCorreo: ErrorPerfil? = null,
    val guardado: Boolean = false,
    val modoEdicion: Boolean = true
)

enum class ErrorPerfil(val espanol: String, val turco: String) {
    NOMBRE_OBLIGATORIO("El nombre es obligatorio", "Ad zorunludur"),
    NOMBRE_CORTO("El nombre es muy corto", "Ad çok kısa"),
    CORREO_OBLIGATORIO("El correo es obligatorio", "E-posta adresi zorunludur"),
    CORREO_INVALIDO("El correo no es válido", "E-posta adresi geçersiz")
}