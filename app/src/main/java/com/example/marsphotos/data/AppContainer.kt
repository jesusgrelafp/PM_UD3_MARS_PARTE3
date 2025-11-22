package com.example.marsphotos.data

import com.example.marsphotos.network.MarsApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory

/**
 * Contenedor de dependencias de la aplicación.
 *
 * Esta interfaz define el conjunto de dependencias que estarán disponibles
 * para ser usadas en las diferentes capas del proyecto. Su propósito es
 * abstraer cómo y dónde se crean dichas dependencias, de modo que las capas
 * superiores (como ViewModels o pantallas de UI) puedan acceder a ellas sin
 * acoplarse a detalles de implementación.
 *
 * Cada implementación de [AppContainer] es responsable de proporcionar las
 * instancias concretas de estas dependencias.
 */
interface AppContainer {

    /**
     * Repositorio encargado de obtener las fotos de Marte.
     *
     * Las implementaciones del contenedor deben suministrar una instancia que
     * cumpla el contrato de [MarsPhotosRepository], permitiendo intercambiar
     * fácilmente la fuente de datos (por ejemplo, por versiones de prueba).
     */
    val marsPhotosRepository: MarsPhotosRepository
}

/**
 * Implementación por defecto del contenedor de dependencias para la aplicación.
 *
 * Esta clase configura y proporciona las dependencias reales utilizadas en tiempo de ejecución, incluyendo:
 * - La instancia de Retrofit configurada con "kotlinx.serialization"
 * - El servicio de red [MarsApiService]
 * - El repositorio [MarsPhotosRepository]
 *
 * Las dependencias se crean de forma *perezosa* ("lazy") para evitar costos
 * innecesarios durante el arranque de la aplicación.
 */
class DefaultAppContainer : AppContainer {

    /**
     * URL base del servidor desde el cual se obtienen las fotografías de Marte.
     */
    private val baseUrl = "https://android-kotlin-fun-mars-server.appspot.com"

    /**
     * Instancia de Retrofit configurada con:
     * - Convertidor JSON basado en "kotlinx.serialization"
     * - Una URL base establecida en [baseUrl]
     */
    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(
            Json.asConverterFactory("application/json".toMediaType())
        )
        .baseUrl(baseUrl)
        .build()

    /**
     * Servicio de la API de Marte generado por Retrofit.
     *
     * Se inicializa solo cuando se accede por primera vez, optimizando
     * el uso de recursos.
     */
    private val retrofitService: MarsApiService by lazy {
        retrofit.create(MarsApiService::class.java)
    }

    /**
     * Repositorio que obtiene las fotos de Marte desde la red mediante
     * [MarsApiService].
     *
     * Se instancia de manera perezosa para asegurar que se cree únicamente
     * cuando realmente sea necesario.
     */
    override val marsPhotosRepository: MarsPhotosRepository by lazy {
        NetworkMarsPhotosRepository(retrofitService)
    }
}
