package com.example.marsphotos

import android.app.Application
import com.example.marsphotos.data.AppContainer
import com.example.marsphotos.data.DefaultAppContainer

/**
 * Clase `Application` principal de la app Mars Photos.
 *
 * Su función es inicializar y mantener instancias globales que estarán disponibles
 * durante todo el ciclo de vida de la aplicación. En particular, esta clase se
 * encarga de crear el contenedor de dependencias [AppContainer], el cual provee
 * objetos clave como repositorios y servicios de red.
 *
 * Al extender [Application], esta clase se instancia antes que cualquier actividad,
 * lo cual la convierte en un lugar ideal para configurar recursos compartidos.
 */
class MarsPhotosApplication : Application() {

    /**
     * Contenedor de dependencias utilizado por toda la aplicación.
     *
     * Se declara como "lateinit" ya que se inicializa en [onCreate], garantizando
     * que estará disponible antes de ser utilizado, típicamente por ViewModels
     * u otros componentes que lo requieran.
     */
    lateinit var container: AppContainer

    /**
     * Inicializa el contenedor de dependencias cuando la aplicación arranca.
     *
     * Este metodo es llamado una sola vez durante la vida del proceso de la app,
     * permitiendo configurar recursos globales como el contenedor DI, servicios
     * de red o sistemas de logging.
     */
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
