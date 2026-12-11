package com.example.terralog.dominio

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidacionesCamposTest {

    private val unDia = 86_400_000L

    @Test
    fun tipo_de_equipo_es_obligatorio() {
        assertEquals("Selecciona el tipo de equipo", Validaciones.validarTipoEquipo(null))
        assertNull(Validaciones.validarTipoEquipo(TipoEquipo.TRANSFORMADOR))
    }

    @Test
    fun instalacion_es_obligatoria() {
        assertNotNull(Validaciones.validarInstalacion(null))
        assertNull(Validaciones.validarInstalacion(1L))
    }

    @Test
    fun texto_obligatorio_valida_vacio_corto_y_largo() {
        assertEquals("Ingresa la marca", Validaciones.validarTextoObligatorio("", "la marca"))
        assertEquals("Debe tener al menos 2 caracteres", Validaciones.validarTextoObligatorio("a", "la marca"))
        assertEquals("Máximo 200 caracteres", Validaciones.validarTextoObligatorio("a".repeat(201), "la marca"))
        assertNull(Validaciones.validarTextoObligatorio("Siemens", "la marca"))
    }

    @Test
    fun comentario_es_opcional_pero_con_maximo() {
        assertNull(Validaciones.validarComentario(""))
        assertNotNull(Validaciones.validarComentario("a".repeat(201)))
    }

    @Test
    fun maximo_de_contactos_debe_ser_numero_positivo() {
        assertNull(Validaciones.validarMaxContactos("60"))
        assertNotNull(Validaciones.validarMaxContactos("0"))
        assertNotNull(Validaciones.validarMaxContactos("abc"))
    }

    @Test
    fun temperatura_acepta_coma_y_rechaza_fuera_de_rango() {
        assertNull(Validaciones.validarTemperatura("25,5"))
        assertNotNull(Validaciones.validarTemperatura("100"))
        assertEquals("Campo obligatorio", Validaciones.validarTemperatura(""))
    }

    @Test
    fun humedad_va_de_0_a_100() {
        assertNull(Validaciones.validarHumedad("50"))
        assertNotNull(Validaciones.validarHumedad("101"))
    }

    @Test
    fun calibracion_vence_un_dia_despues_de_la_fecha() {
        assertFalse(Validaciones.estaVencido(1000L, 1000L))
        assertTrue(Validaciones.estaVencido(0L, unDia))
    }

    @Test
    fun instrumento_debe_estar_seleccionado_y_con_calibracion_vigente() {
        assertEquals("Selecciona el instrumento utilizado", Validaciones.validarInstrumento(null, 0L))
        assertNotNull(Validaciones.validarInstrumento(0L, unDia * 2))
        assertNull(Validaciones.validarInstrumento(unDia * 10, unDia))
    }

    @Test
    fun variacion_sin_valor_anterior_no_se_puede_calcular() {
        assertNull(Variacion.porcentual(5.0, 0.0))
    }

    @Test
    fun variacion_en_el_umbral_exacto_no_es_significativa() {
        assertFalse(Variacion.esSignificativa(25.0))
        assertTrue(Variacion.esSignificativa(-30.0))
    }
}