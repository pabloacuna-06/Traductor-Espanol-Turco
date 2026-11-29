package com.example.traductor_espanol_turco.domain

import com.example.traductor_espanol_turco.model.ErrorPerfil

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidadorPerfilTest {

    @Test
    fun `perfil correcto es valido`() {
        val resultado = ValidadorPerfil.validar(
            nombre = "Cristóbal",
            correo = "cristobal@example.com"
        )

        assertTrue(resultado.esValido)
        assertNull(resultado.errorNombre)
        assertNull(resultado.errorCorreo)
    }

    @Test
    fun `campos vacios muestran errores obligatorios`() {
        val resultado = ValidadorPerfil.validar(" ", " ")

        assertFalse(resultado.esValido)
        assertEquals(ErrorPerfil.NOMBRE_OBLIGATORIO, resultado.errorNombre)
        assertEquals(ErrorPerfil.CORREO_OBLIGATORIO, resultado.errorCorreo)
    }

    @Test
    fun `nombre muy corto es rechazado`() {
        val resultado = ValidadorPerfil.validar("A", "ana@example.com")

        assertEquals(ErrorPerfil.NOMBRE_CORTO, resultado.errorNombre)
    }

    @Test
    fun `correo invalido es rechazado`() {
        val resultado = ValidadorPerfil.validar("Ana", "correo-invalido")

        assertEquals(ErrorPerfil.CORREO_INVALIDO, resultado.errorCorreo)
    }
}