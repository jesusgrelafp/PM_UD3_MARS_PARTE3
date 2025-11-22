package com.example.marsphotos.network

import com.example.marsphotos.model.MarsPhoto
import retrofit2.http.GET

/**
 * Servicio de red que define los endpoints utilizados para obtener
 * información desde la API de fotos de Marte.
 *
 * Esta interfaz es interpretada por Retrofit, que genera automáticamente
 * la implementación concreta del servicio en tiempo de ejecución.
 *
 * Cada metodo aqui declarado representa una operación HTTP y su respuesta
 * será manejada por Retrofit según los convertidores configurados.
 */
interface MarsApiService {

    /**
     * Realiza una petición HTTP GET al endpoint "photos".
     *
     * Esta función es "suspend", lo que permite ejecutarla dentro de
     * corrutinas sin bloquear el hilo principal.
     *
     * @return Una lista de objetos [MarsPhoto] recuperados desde la API.
     * @throws retrofit2.HttpException si el servidor responde con un código HTTP no exitoso.
     * @throws java.io.IOException si ocurre un problema de red o conectividad.
     */
    @GET("photos")
    suspend fun getPhotos(): List<MarsPhoto>
}
