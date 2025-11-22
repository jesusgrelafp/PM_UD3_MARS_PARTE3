package com.example.marsphotos.data

import com.example.marsphotos.model.MarsPhoto
import com.example.marsphotos.network.MarsApiService

/**
 * Contrato para el repositorio encargado de obtener las fotos de Marte.
 *
 * Esta interfaz abstrae la fuente de datos, permitiendo que la capa superior
 * (por ejemplo, ViewModels) no dependa de implementaciones concretas.
 *
 * Gracias a este contrato, es posible intercambiar la implementación por una
 * versión falsa o de prueba en entornos de testing.
 */
interface MarsPhotosRepository {

    /**
     * Obtiene una lista de fotografías de Marte.
     *
     * Esta función es "suspend", ya que normalmente implica realizar operaciones
     * de red o de acceso a datos que no deben ejecutarse en el hilo principal.
     *
     * @return Una lista de objetos [MarsPhoto] obtenidos desde la fuente de datos.
     * @throws java.io.IOException si ocurre un error de conectividad.
     * @throws retrofit2.HttpException si el servidor responde con un código no exitoso.
     */
    suspend fun getMarsPhotos(): List<MarsPhoto>
}

/**
 * Implementación del repositorio que obtiene los datos desde una fuente remota
 * a través del servicio de red [MarsApiService].
 *
 * Esta clase delega directamente las solicitudes al servicio HTTP, actuando como
 * puente entre la capa de red y la capa que consume los datos (por ejemplo, ViewModel).
 *
 * @property marsApiService Servicio Retrofit utilizado para realizar las
 * peticiones HTTP a la API de fotos de Marte.
 */
class NetworkMarsPhotosRepository( private val marsApiService: MarsApiService ) : MarsPhotosRepository {

    /**
     * Recupera la lista de fotos de Marte desde la API remota.
     *
     * Este metodo simplemente delega la solicitud al servicio HTTP definido
     * por Retrofit.
     *
     * @return Lista de fotografías devueltas por la API.
     */
    override suspend fun getMarsPhotos(): List<MarsPhoto> {
        return marsApiService.getPhotos()
    }
}
