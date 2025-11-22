package com.example.marsphotos.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.marsphotos.MarsPhotosApplication
import com.example.marsphotos.data.MarsPhotosRepository
import com.example.marsphotos.model.MarsPhoto
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

/**
 * Representa los diferentes estados posibles de la interfaz gráfica durante
 * la obtención de fotos de Marte.
 *
 * Esta interfaz sellada garantiza que solo existan los estados definidos aquí,
 * permitiendo un manejo seguro y exhaustivo desde la UI.
 */
sealed interface MarsUiState {

    /**
     * Estado que representa una carga exitosa.
     *
     * @property photos Cadena que indicará la cantidad de fotos recuperadas.
     */

    data class Success(val photos: List<MarsPhoto>) : MarsUiState
    /**
     * Estado que indica que ocurrió un error durante la obtención de datos,
     * ya sea por fallo de red, servidor o excepciones inesperadas.
     */
    object Error : MarsUiState

    /**
     * Estado que indica que la información se está cargando, generalmente usado
     * para mostrar indicadores de progreso en pantalla.
     */
    object Loading : MarsUiState
}

/**
 * ViewModel encargado de gestionar la lógica de negocio relacionada con la
 * obtención de fotos de Marte. Consulta al repositorio, procesa los datos y
 * expone un estado observable para la UI.
 *
 * @property marsPhotosRepository Repositorio encargado de proveer los datos
 * de las fotos de Marte.
 */
class MarsViewModel(
    private val marsPhotosRepository: MarsPhotosRepository
) : ViewModel() {

    /**
     * Representa el estado actual de la interfaz. La UI observa esta propiedad
     * para reaccionar ante cambios (cargando, error o éxito).
     *
     * Esta variable es mutable dentro del ViewModel, pero su setter es privado
     * para garantizar que solo la lógica interna pueda modificarla.
     */
    var marsUiState: MarsUiState by mutableStateOf(MarsUiState.Loading)
        private set

    /**
     * Inicializa el ViewModel desencadenando la carga inicial de fotos.
     *
     * Al instanciarse, se ejecuta automáticamente una llamada para obtener
     * los datos desde el repositorio y actualizar el estado de la UI.
     */
    init {
        getMarsPhotos()
    }

    /**
     * Obtiene la lista de fotos desde el repositorio y actualiza el estado
     * observable de la UI.
     *
     * La llamada se ejecuta dentro de `viewModelScope`, asegurando que
     * la corrutina se cancele automáticamente cuando el ViewModel se destruya.
     *
     * Comportamiento:
     * - Cambia el estado a [MarsUiState.Loading] antes de iniciar la solicitud.
     * - Si la petición es exitosa, cambia el estado a [MarsUiState.Success]
     *   indicando cuántas fotos se recuperaron.
     * - Si ocurre un error de red ([IOException]) o error HTTP ([HttpException]),
     *   cambia el estado a [MarsUiState.Error].
     */
    fun getMarsPhotos() {
        viewModelScope.launch {
            marsUiState = MarsUiState.Loading
            marsUiState = try {
                    MarsUiState.Success(marsPhotosRepository.getMarsPhotos())
            } catch (e: IOException) {
                MarsUiState.Error
            } catch (e: HttpException) {
                MarsUiState.Error
            }
        }
    }

    companion object {

        /**
         * Factory utilizada para crear instancias de [MarsViewModel] con sus
         * dependencias requeridas. Permite que el ViewModel se integre
         * correctamente con Jetpack ViewModel y su ciclo de vida.
         *
         * La Factory recupera la instancia de [MarsPhotosApplication] para
         * acceder al contenedor de dependencias y obtener el repositorio.
         */
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as MarsPhotosApplication)
                val marsPhotosRepository = application.container.marsPhotosRepository
                MarsViewModel(marsPhotosRepository = marsPhotosRepository)
            }
        }
    }
}
