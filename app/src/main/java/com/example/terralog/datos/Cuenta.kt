package com.example.terralog.datos

import com.example.terralog.datos.entidades.Usuario
import org.json.JSONObject
import retrofit2.Response

class Respuesta(val ok: Boolean, val mensaje: String? = null, val usuario: Usuario? = null)

object Cuenta {
    private fun Response<*>.aRespuesta(): Respuesta {
        if (isSuccessful) return Respuesta(true, null, body() as? Usuario)
        val texto = try {
            JSONObject(errorBody()?.string().orEmpty()).optString("mensaje")
        } catch (e: Exception) {
            ""
        }
        return Respuesta(false, texto.ifBlank { "No se pudo completar la operación" })
    }

    private suspend fun llamar(bloque: suspend () -> Response<*>): Respuesta =
        try {
            bloque().aRespuesta()
        } catch (e: Exception) {
            Respuesta(false, "No hay conexión con el servidor")
        }

    suspend fun solicitarCodigo(correo: String) =
        llamar { Api.usuarios.solicitarCodigo(mapOf("correo" to correo)) }

    suspend fun confirmarCodigo(correo: String, codigo: String, nuevaClave: String) =
        llamar { Api.usuarios.confirmarCodigo(mapOf("correo" to correo, "codigo" to codigo, "nuevaClave" to nuevaClave)) }

    suspend fun registrar(nombre: String, rut: String, correo: String, clave: String) =
        llamar { Api.usuarios.registrar(mapOf("nombre" to nombre, "rut" to rut, "correo" to correo, "clave" to clave)) }

    suspend fun actualizarPerfil(id: Long, nombre: String, correo: String) =
        llamar { Api.usuarios.actualizarPerfil(id, mapOf("nombre" to nombre, "correo" to correo)) }

    suspend fun cambiarClave(id: Long, actual: String, nueva: String) =
        llamar { Api.usuarios.cambiarClave(id, mapOf("actual" to actual, "nueva" to nueva)) }
}