package com.example.terralog.ui.pantallas

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.terralog.datos.Cuenta
import com.example.terralog.dominio.Validaciones
import kotlinx.coroutines.launch

class RestablecerViewModel(app: Application) : AndroidViewModel(app) {
    var correo by mutableStateOf("")
        private set
    var codigo by mutableStateOf("")
        private set
    var clave by mutableStateOf("")
        private set
    var errorCorreo by mutableStateOf<String?>(null)
        private set
    var errorCodigo by mutableStateOf<String?>(null)
        private set
    var errorClave by mutableStateOf<String?>(null)
        private set
    var codigoEnviado by mutableStateOf(false)
        private set
    var terminado by mutableStateOf(false)
        private set
    var mensaje by mutableStateOf<String?>(null)
        private set
    var exito by mutableStateOf(false)
        private set
    var cargando by mutableStateOf(false)
        private set

    fun cambiarCorreo(texto: String) {
        correo = texto
        errorCorreo = Validaciones.validarCorreo(texto)
        mensaje = null
    }

    fun cambiarCodigo(texto: String) {
        codigo = texto.filter { it.isDigit() }.take(6)
        errorCodigo = if (codigo.length == 6) null else "El código tiene 6 dígitos"
        mensaje = null
    }

    fun cambiarClave(texto: String) {
        clave = texto
        errorClave = Validaciones.validarClave(texto)
        mensaje = null
    }

    fun pedirCodigo(alError: () -> Unit) {
        errorCorreo = Validaciones.validarCorreo(correo)
        if (errorCorreo != null) {
            alError()
            return
        }
        viewModelScope.launch {
            cargando = true
            val r = Cuenta.solicitarCodigo(correo.trim())
            cargando = false
            exito = r.ok
            if (r.ok) {
                codigoEnviado = true
                mensaje = "Te enviamos un código de 6 dígitos (simulado: aparece en la consola del servidor). Vence en 10 minutos."
            } else {
                mensaje = r.mensaje
                alError()
            }
        }
    }

    fun confirmar(alError: () -> Unit) {
        errorCodigo = if (codigo.length == 6) null else "El código tiene 6 dígitos"
        errorClave = Validaciones.validarClave(clave)
        if (errorCodigo != null || errorClave != null) {
            alError()
            return
        }
        viewModelScope.launch {
            cargando = true
            val r = Cuenta.confirmarCodigo(correo.trim(), codigo, clave)
            cargando = false
            exito = r.ok
            if (r.ok) {
                terminado = true
                mensaje = "Contraseña actualizada. Ya puedes ingresar."
            } else {
                mensaje = r.mensaje
                alError()
            }
        }
    }
}