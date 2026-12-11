package com.example.terralog.dominio

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PermisosTest {

    @Test
    fun cliente_no_puede_registrar_pero_los_demas_si() {
        assertFalse(Permisos.puedeRegistrar(Rol.CLIENTE))
        assertTrue(Permisos.puedeRegistrar(Rol.TECNICO))
    }

    @Test
    fun solo_ingeniero_y_jefe_pueden_formalizar() {
        assertTrue(Permisos.puedeFormalizar(Rol.INGENIERO))
        assertTrue(Permisos.puedeFormalizar(Rol.JEFE_TECNICO))
        assertFalse(Permisos.puedeFormalizar(Rol.TECNICO))
        assertFalse(Permisos.puedeFormalizar(Rol.CLIENTE))
    }

    @Test
    fun tecnico_edita_solo_su_borrador() {
        assertTrue(Permisos.puedeEditar(Rol.TECNICO, EstadoProtocolo.BORRADOR, true))
        assertFalse(Permisos.puedeEditar(Rol.TECNICO, EstadoProtocolo.BORRADOR, false))
    }

    @Test
    fun ingeniero_edita_borrador_ajeno_pero_no_uno_formalizado() {
        assertTrue(Permisos.puedeEditar(Rol.INGENIERO, EstadoProtocolo.BORRADOR, false))
        assertFalse(Permisos.puedeEditar(Rol.INGENIERO, EstadoProtocolo.FORMALIZADO, true))
    }

    @Test
    fun cliente_nunca_edita() {
        assertFalse(Permisos.puedeEditar(Rol.CLIENTE, EstadoProtocolo.BORRADOR, true))
    }

    @Test
    fun cliente_no_tiene_acciones() {
        assertTrue(Permisos.acciones(Rol.CLIENTE, EstadoProtocolo.BORRADOR).isEmpty())
    }

    @Test
    fun tecnico_en_borrador_solo_registra_en_terreno() {
        assertEquals(
            listOf(AccionProtocolo.REGISTRAR_EN_TERRENO),
            Permisos.acciones(Rol.TECNICO, EstadoProtocolo.BORRADOR)
        )
    }

    @Test
    fun ingeniero_en_borrador_registra_o_anula() {
        assertEquals(
            listOf(AccionProtocolo.REGISTRAR_EN_TERRENO, AccionProtocolo.ANULAR),
            Permisos.acciones(Rol.INGENIERO, EstadoProtocolo.BORRADOR)
        )
    }

    @Test
    fun ingeniero_con_protocolo_registrado_puede_formalizar_observar_o_anular() {
        assertEquals(
            listOf(AccionProtocolo.FORMALIZAR, AccionProtocolo.OBSERVAR, AccionProtocolo.ANULAR),
            Permisos.acciones(Rol.INGENIERO, EstadoProtocolo.REGISTRADO_EN_TERRENO)
        )
    }

    @Test
    fun tecnico_con_protocolo_registrado_no_tiene_acciones() {
        assertTrue(Permisos.acciones(Rol.TECNICO, EstadoProtocolo.REGISTRADO_EN_TERRENO).isEmpty())
    }

    @Test
    fun protocolo_formalizado_ya_no_tiene_acciones() {
        assertTrue(Permisos.acciones(Rol.INGENIERO, EstadoProtocolo.FORMALIZADO).isEmpty())
    }
}