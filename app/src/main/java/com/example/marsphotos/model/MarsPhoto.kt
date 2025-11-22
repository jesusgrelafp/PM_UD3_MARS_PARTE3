package com.example.marsphotos.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Representa una fotografía obtenida desde la API de Marte.
 *
 * Esta clase es serializable mediante "kotlinx.serialization", lo que permite
 * convertir automáticamente los datos JSON proporcionados por el servicio web
 * en objetos Kotlin
 *
 * El modelo refleja directamente la estructura de la respuesta de la API.
 *
 * @property id Identificador único de la fotografía proporcionado por el servidor.
 * @property imgSrc URL de la imagen asociada a la fotografía.
 * Se obtiene desde el campo JSON "img_src" gracias a la anotación [SerialName].
 */
@Serializable
data class MarsPhoto(
    val id: String,

    @SerialName(value = "img_src")
    val imgSrc: String
)
