package com.example.terralog.dominio

import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Calendar

class FormatoTest {

    private fun fechaDePrueba(): Long {
        val calendario = Calendar.getInstance()
        calendario.set(2026, Calendar.DECEMBER, 11, 13, 30, 0)
        return calendario.timeInMillis
    }

    @Test
    fun fecha_se_muestra_dia_mes_anio() {
        assertEquals("11-12-2026", Formato.fecha(fechaDePrueba()))
    }

    @Test
    fun fechaHora_incluye_hora_y_minutos() {
        assertEquals("11-12-2026 13:30", Formato.fechaHora(fechaDePrueba()))
    }

    @Test
    fun numero_usa_punto_de_miles_y_coma_decimal() {
        assertEquals("1.500,5", Formato.numero(1500.5))
        assertEquals("10", Formato.numero(10.0))
    }

    @Test
    fun variacion_lleva_signo_y_porcentaje() {
        assertEquals("-37,8 %", Formato.variacion(-37.8))
        assertEquals("+5,0 %", Formato.variacion(5.0))
    }
}