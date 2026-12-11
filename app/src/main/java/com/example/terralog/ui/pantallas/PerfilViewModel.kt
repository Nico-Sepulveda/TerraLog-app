package com.example.terralog.ui.pantallas

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.terralog.datos.Cuenta
import com.example.terralog.datos.Sesion
import com.example.terralog.dominio.Validaciones
import kotlinx.coroutines.launch

class PerfilViewModel(app: Application) : AndroidViewModel(app) {
    private val usuarioId = Sesion.usuario?.id ?: 0L

    var nombre by mutableStateOf(Sesion.usuario?.nombre ?: "")
        private set
    var correo by mutableStateOf(Sesion.usuario?.correo ?: "")
        private set
    var errorNombre by mutableStateOf<String?>(null)
        private set
    var errorCorreo by mutableStateOf<String?>(null)
        private set
    var mensajePerfil by mutableStateOf<String?>(null)
        private set
    var exitoPerfil by mutableStateOf(false)
        private set

    var actual by mutableStateOf("")
        private set
    var nueva by mutableStateOf("")
        private set
    var repetir by mutableStateOf("")
        private set
    var errorActual by mutableStateOf<String?>(null)
        private set
    var errorNueva by mutableStateOf<String?>(null)
        private set
    var errorRepetir by mutableStateOf<String?>(null)
        private set
    var mensajeClave by mutableStateOf<String?>(null)
        private set
    var exitoClave by mutableStateOf(false)
        private set

    var cargando by mutableStateOf(false)
        private set

    fun cambiarNombre(texto: String) {
        nombre = texto
        errorNombre = Validaciones.validarTextoObligatorio(texto, "tu nombre")
        mensajePerfil = null
    }

    fun cambiarCorreo(texto: String) {
        correo = texto
        errorCorreo = Validaciones.validarCorreo(texto)
        mensajePerfil = null
    }

    fun cambiarActual(texto: String) {
        actual = texto
        errorActual = if (texto.isEmpty()) "Ingresa tu contraseña actual" else null
        mensajeClave = null
    }

    fun cambiarNueva(texto: String) {
        nueva = texto
        errorNueva = Validaciones.validarClave(texto)
        mensajeClave = null
    }

    fun cambiarRepetir(texto: String) {
        repetir = texto
        errorRepetir = if (texto != nueva) "Las contraseñas no coinciden" else null
        mensajeClave = null
    }

    fun guardarPerfil(alError: () -> Unit) {
        errorNombre = Validaciones.validarTextoObligatorio(nombre, "tu nombre")
        errorCorreo = Validaciones.validarCorreo(correo)
        if (errorNombre != null || errorCorreo != null) {
            alError()
            return
        }
        viewModelScope.launch {
            cargando = true
            val r = Cuenta.actualizarPerfil(usuarioId, nombre.trim(), correo.trim())
            cargando = false
            exitoPerfil = r.ok
            if (r.ok) {
                r.usuario?.let { Sesion.iniciar(it) }
                mensajePerfil = "Perfil actualizado."
            } else {
                mensajePerfil = r.mensaje
                alError()
            }
        }
    }

    fun guardarClave(alError: () -> Unit) {
        errorActual = if (actual.isEmpty()) "Ingresa tu contraseña actual" else null
        errorNueva = Validaciones.validarClave(nueva)
        errorRepetir = if (repetir != nueva) "Las contraseñas no coinciden" else null
        if (errorActual != null || errorNueva != null || errorRepetir != null) {
            alError()
            return
        }
        viewModelScope.launch {
            cargando = true
            val r = Cuenta.cambiarClave(usuarioId, actual, nueva)
            cargando = false
            exitoClave = r.ok
            if (r.ok) {
                actual = ""
                nueva = ""
                repetir = ""
                mensajeClave = "Contraseña actualizada."
            } else {
                mensajeClave = r.mensaje
                alError()
            }
        }
    }
}