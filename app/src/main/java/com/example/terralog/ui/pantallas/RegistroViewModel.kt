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

class RegistroViewModel(app: Application) : AndroidViewModel(app) {
    var nombre by mutableStateOf("")
        private set
    var rut by mutableStateOf("")
        private set
    var correo by mutableStateOf("")
        private set
    var clave by mutableStateOf("")
        private set
    var errorNombre by mutableStateOf<String?>(null)
        private set
    var errorRut by mutableStateOf<String?>(null)
        private set
    var errorCorreo by mutableStateOf<String?>(null)
        private set
    var errorClave by mutableStateOf<String?>(null)
        private set
    var mensaje by mutableStateOf<String?>(null)
        private set
    var exito by mutableStateOf(false)
        private set
    var cargando by mutableStateOf(false)
        private set

    private fun validarRut(texto: String): String? =
        if (texto.trim().length < 8) "Ingresa un RUT válido (ej. 12.345.678-9)" else null

    fun cambiarNombre(texto: String) {
        nombre = texto
        errorNombre = Validaciones.validarTextoObligatorio(texto, "tu nombre")
        mensaje = null
    }

    fun cambiarRut(texto: String) {
        rut = texto
        errorRut = validarRut(texto)
        mensaje = null
    }

    fun cambiarCorreo(texto: String) {
        correo = texto
        errorCorreo = Validaciones.validarCorreo(texto)
        mensaje = null
    }

    fun cambiarClave(texto: String) {
        clave = texto
        errorClave = Validaciones.validarClave(texto)
        mensaje = null
    }

    fun registrar(alExito: () -> Unit, alError: () -> Unit) {
        errorNombre = Validaciones.validarTextoObligatorio(nombre, "tu nombre")
        errorRut = validarRut(rut)
        errorCorreo = Validaciones.validarCorreo(correo)
        errorClave = Validaciones.validarClave(clave)
        if (errorNombre != null || errorRut != null || errorCorreo != null || errorClave != null) {
            alError()
            return
        }
        viewModelScope.launch {
            cargando = true
            val r = Cuenta.registrar(nombre.trim(), rut.trim(), correo.trim(), clave)
            cargando = false
            if (!r.ok) {
                exito = false
                mensaje = r.mensaje
                alError()
                return@launch
            }
            val usuario = r.usuario
            if (usuario != null) {
                Sesion.iniciar(usuario)
                alExito()
            } else {
                exito = true
                mensaje = "Cuenta creada. Ya puedes ingresar."
            }
        }
    }
}