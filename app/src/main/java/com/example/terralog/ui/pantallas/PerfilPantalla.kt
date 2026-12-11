package com.example.terralog.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.terralog.datos.Sesion
import com.example.terralog.recursos.Vibracion
import com.example.terralog.ui.componentes.BarraSuperior
import com.example.terralog.ui.componentes.BotonPrincipal
import com.example.terralog.ui.componentes.CampoTexto
import com.example.terralog.ui.theme.Dimens

@Composable
fun PerfilPantalla(
    alVolver: () -> Unit,
    vm: PerfilViewModel = viewModel()
) {
    val contexto = LocalContext.current
    val alError = { Vibracion.error(contexto) }

    Scaffold(
        topBar = { BarraSuperior(titulo = "Mi perfil", alVolver = alVolver) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .imePadding()
                .padding(Dimens.espacioPantalla),
            verticalArrangement = Arrangement.spacedBy(Dimens.espacioMedio)
        ) {
            Text(
                text = "Rol: ${Sesion.rol().nombre}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(text = "Mis datos", style = MaterialTheme.typography.titleMedium)
            CampoTexto(
                valor = vm.nombre,
                alCambiar = vm::cambiarNombre,
                etiqueta = "Nombre completo",
                icono = Icons.Default.Person,
                error = vm.errorNombre
            )
            CampoTexto(
                valor = vm.correo,
                alCambiar = vm::cambiarCorreo,
                etiqueta = "Correo",
                icono = Icons.Default.Email,
                error = vm.errorCorreo,
                tipoTeclado = KeyboardType.Email
            )
            vm.mensajePerfil?.let {
                Text(
                    text = it,
                    color = if (vm.exitoPerfil) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            BotonPrincipal(
                texto = "Guardar cambios",
                alHacerClic = { vm.guardarPerfil(alError) },
                habilitado = !vm.cargando
            )

            Spacer(modifier = Modifier.height(Dimens.espacioMedio))
            Text(text = "Cambiar contraseña", style = MaterialTheme.typography.titleMedium)
            CampoTexto(
                valor = vm.actual,
                alCambiar = vm::cambiarActual,
                etiqueta = "Contraseña actual",
                icono = Icons.Default.Lock,
                error = vm.errorActual,
                esClave = true
            )
            CampoTexto(
                valor = vm.nueva,
                alCambiar = vm::cambiarNueva,
                etiqueta = "Nueva contraseña",
                icono = Icons.Default.Lock,
                error = vm.errorNueva,
                esClave = true
            )
            CampoTexto(
                valor = vm.repetir,
                alCambiar = vm::cambiarRepetir,
                etiqueta = "Repetir nueva contraseña",
                icono = Icons.Default.Lock,
                error = vm.errorRepetir,
                esClave = true
            )
            vm.mensajeClave?.let {
                Text(
                    text = it,
                    color = if (vm.exitoClave) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            BotonPrincipal(
                texto = "Cambiar contraseña",
                alHacerClic = { vm.guardarClave(alError) },
                habilitado = !vm.cargando
            )
        }
    }
}