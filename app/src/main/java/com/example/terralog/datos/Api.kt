package com.example.terralog.datos

import com.example.terralog.datos.entidades.Cliente
import com.example.terralog.datos.entidades.Equipo
import com.example.terralog.datos.entidades.Instalacion
import com.example.terralog.datos.entidades.Medicion
import com.example.terralog.datos.entidades.Prueba
import com.example.terralog.datos.entidades.Usuario
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiUsuarios {
    @POST("usuarios/login")
    suspend fun iniciarSesion(@Body datos: Map<String, String>): Usuario

    @POST("usuarios/registro")
    suspend fun registrar(@Body datos: Map<String, String>): Response<Usuario>

    @POST("usuarios/recuperar/solicitar")
    suspend fun solicitarCodigo(@Body datos: Map<String, String>): Response<ResponseBody>

    @POST("usuarios/recuperar/confirmar")
    suspend fun confirmarCodigo(@Body datos: Map<String, String>): Response<ResponseBody>

    @PUT("usuarios/{id}/perfil")
    suspend fun actualizarPerfil(@Path("id") id: Long, @Body datos: Map<String, String>): Response<Usuario>

    @PUT("usuarios/{id}/clave")
    suspend fun cambiarClave(@Path("id") id: Long, @Body datos: Map<String, String>): Response<ResponseBody>
}

interface ApiClientes {
    @GET("clientes")
    suspend fun clientes(): List<Cliente>

    @GET("instalaciones")
    suspend fun instalaciones(): List<Instalacion>
}

interface ApiEquipos {
    @GET("equipos")
    suspend fun todos(): List<Equipo>

    @GET("equipos")
    suspend fun deCliente(@Query("clienteId") clienteId: Long): List<Equipo>

    @GET("equipos")
    suspend fun deInstalacion(@Query("instalacionId") instalacionId: Long): List<Equipo>

    @GET("equipos/{id}")
    suspend fun equipo(@Path("id") id: Long): Equipo

    @POST("equipos")
    suspend fun crear(@Body datos: @JvmSuppressWildcards Map<String, Any?>): Equipo

    @DELETE("equipos/{id}")
    suspend fun eliminar(@Path("id") id: Long): Response<Unit>
}

class InstrumentoDto(
    val id: Long,
    val nombre: String,
    val marcaModelo: String,
    val nroSerie: String,
    val vencimientoCalibracion: String
)

interface ApiInstrumentos {
    @GET("instrumentos")
    suspend fun todos(): List<InstrumentoDto>
}

class ProtocoloDto(
    val id: Long,
    val numero: String,
    val equipoId: Long,
    val tecnicoId: Long,
    val fechaHora: String,
    val temperatura: Double,
    val humedad: Double,
    val estado: String,
    val resultadoGlobal: String?,
    val motivo: String?,
    val comentarioIngeniero: String?,
    val formalizadoPorId: Long?,
    val fechaFormalizacion: String?
)

interface ApiProtocolos {
    @GET("protocolos")
    suspend fun deEquipo(@Query("equipoId") equipoId: Long, @Query("rol") rol: String): List<ProtocoloDto>

    @GET("protocolos/{id}")
    suspend fun protocolo(@Path("id") id: Long): ProtocoloDto

    @POST("protocolos")
    suspend fun crear(@Body datos: @JvmSuppressWildcards Map<String, Any?>): ProtocoloDto

    @PATCH("protocolos/{id}/estado")
    suspend fun cambiarEstado(@Path("id") id: Long, @Body datos: @JvmSuppressWildcards Map<String, Any?>): ResponseBody
}

class PruebaDetalle(val prueba: Prueba, val mediciones: List<Medicion>)

interface ApiPruebas {
    @GET("pruebas")
    suspend fun deProtocolo(@Query("protocoloId") protocoloId: Long): List<Prueba>

    @GET("pruebas/{id}")
    suspend fun detalle(@Path("id") id: Long): PruebaDetalle
}

object Api {
    const val SERVIDOR = "192.168.1.92"
    const val PUERTO = 8080

    private val retrofit = Retrofit.Builder()
        .baseUrl("http://$SERVIDOR:$PUERTO/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val usuarios: ApiUsuarios = retrofit.create(ApiUsuarios::class.java)
    val clientes: ApiClientes = retrofit.create(ApiClientes::class.java)
    val equipos: ApiEquipos = retrofit.create(ApiEquipos::class.java)
    val instrumentos: ApiInstrumentos = retrofit.create(ApiInstrumentos::class.java)
    val protocolos: ApiProtocolos = retrofit.create(ApiProtocolos::class.java)
    val pruebas: ApiPruebas = retrofit.create(ApiPruebas::class.java)
}