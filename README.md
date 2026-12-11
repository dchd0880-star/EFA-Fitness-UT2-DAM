# EFA Fitness

Aplicación Android en Java para la práctica evaluable de la UT2 de 2.º DAM. Incluye una portada, un catálogo de actividades deportivas, una pantalla de ubicación y una pantalla informativa. El repositorio conserva la evolución de `v1.0.0` a `v1.1.0`.

## Abrir el proyecto

1. Clona este repositorio y abre su carpeta raíz en Android Studio.
2. Deja que Gradle sincronice el proyecto. Android Studio configura el SDK local en `local.properties`, que está excluido de Git.
3. Selecciona un emulador o un teléfono Android y ejecuta la configuración `app`.
4. Si quieres compilar desde la terminal de Windows, usa `gradlew.bat :app:assembleDebug` desde la raíz.

Se utiliza Android Gradle Plugin 9.4.1, Gradle 9.6.0 y Java 17. El SDK de compilación es 37, el nivel mínimo 24 y el objetivo 35. La aplicación no requiere servicios externos ni claves.

## Pantallas y versiones

| Pantalla | Función |
| --- | --- |
| Portada | Identidad EFA Fitness y navegación a las otras tres Activities. |
| Actividades | Lista de deportes con nombre, descripción y categoría; selección mediante Toast. |
| Ubicación | Solicitud del permiso y visualización de latitud, longitud y estado. |
| Acerca de | Nombre, versión, finalidad, centro y módulo. |

`v1.0.0` reúne las cuatro pantallas y la lista. `v1.1.0` incorpora el formulario para añadir deportes y los recursos en español e inglés.


## Comprobar la ubicación

1. Concede el permiso de ubicación y configura una posición en el emulador. Pulsa **Obtener ubicación** y comprueba que aparecen latitud y longitud.
2. Repite con GPS y red activos; si el GPS tarda, la posición de red debe poder completar la búsqueda.
3. Desactiva un proveedor durante la búsqueda y comprueba que el otro puede continuar. Desactiva ambos para comprobar el mensaje de ubicación desactivada.
4. Deniega el permiso y comprueba que aparece el mensaje correspondiente. Repite sin posición disponible para verificar el tiempo de espera y el botón de reintento.

La rama `feature/location-fallback` se compiló con `:app:assembleDebug` en Windows. Las pruebas de posición y permisos requieren ejecución en dispositivo o emulador.
