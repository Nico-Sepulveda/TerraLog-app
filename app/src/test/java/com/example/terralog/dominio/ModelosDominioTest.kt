package com.example.terralog.dominio

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ModelosDominioTest {

    @Test
    fun estado_desde_texto_conocido_y_desconocido() {
        assertEquals(EstadoProtocolo.FORMALIZADO, EstadoProtocolo.desde("FORMALIZADO"))
        assertEquals(EstadoProtocolo.BORRADOR, EstadoProtocolo.desde("cualquier cosa"))
    }

    @Test
    fun cliente_ve_pendiente_de_formalizacion_en_vez_del_estado_interno() {
        assertEquals("Pendiente de formalización", EstadoProtocolo.REGISTRADO_EN_TERRENO.nombreParaCliente())
        assertEquals("Pendiente de formalización", EstadoProtocolo.OBSERVADO.nombreParaCliente())
        assertEquals("Formalizado", EstadoProtocolo.FORMALIZADO.nombreParaCliente())
    }

    @Test
    fun cliente_no_ve_los_borradores() {
        assertTrue(EstadoProtocolo.FORMALIZADO in EstadoProtocolo.visiblesParaCliente)
        assertFalse(EstadoProtocolo.BORRADOR in EstadoProtocolo.visiblesParaCliente)
    }

    @Test
    fun rol_desde_texto_conocido_y_desconocido() {
        assertEquals(Rol.TECNICO, Rol.desde("TECNICO"))
        assertEquals(Rol.CLIENTE, Rol.desde("otro"))
    }

    @Test
    fun resultado_desde_texto() {
        assertEquals(Resultado.APROBADO, Resultado.desde("APROBADO"))
        assertNull(Resultado.desde(null))
        assertNull(Resultado.desde("otro"))
    }

    @Test
    fun tipo_de_prueba_desde_texto() {
        assertEquals(TipoPrueba.TTR, TipoPrueba.desde("TTR"))
        assertNull(TipoPrueba.desde("otro"))
    }

    @Test
    fun devanados_son_de_resultado_manual_y_aislacion_no() {
        assertTrue(TipoPrueba.DEVANADOS.resultadoManual)
        assertFalse(TipoPrueba.AISLACION_10_MIN.resultadoManual)
    }
}