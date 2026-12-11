package com.example.terralog.dominio

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TipoEquipoTest {

    @Test
    fun tipo_de_equipo_desde_texto_conocido_y_desconocido() {
        assertEquals(TipoEquipo.CELDA_MT, TipoEquipo.desde("CELDA_MT"))
        assertNull(TipoEquipo.desde("otro"))
    }

    @Test
    fun interruptor_y_celda_usan_contactos_pero_transformador_no() {
        assertTrue(TipoEquipo.INTERRUPTOR.usaContactos)
        assertTrue(TipoEquipo.CELDA_MT.usaContactos)
        assertFalse(TipoEquipo.TRANSFORMADOR.usaContactos)
    }

    @Test
    fun transformador_tiene_tres_pruebas() {
        assertEquals(
            listOf(TipoPrueba.AISLACION_10_MIN, TipoPrueba.TTR, TipoPrueba.DEVANADOS),
            TipoEquipo.TRANSFORMADOR.pruebas
        )
    }

    @Test
    fun rele_es_secundario_y_los_demas_primarios() {
        assertEquals(ClaseEquipo.SECUNDARIO, TipoEquipo.RELE_PROTECCION.clase)
        assertEquals(ClaseEquipo.PRIMARIO, TipoEquipo.CABLE_PODER.clase)
        assertEquals("Secundario", ClaseEquipo.SECUNDARIO.nombre)
    }

    @Test
    fun cada_tipo_de_equipo_tiene_al_menos_una_prueba() {
        TipoEquipo.entries.forEach { assertTrue(it.pruebas.isNotEmpty()) }
    }
}