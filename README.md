# ¡Hola Merhaba!

## Descripción del proyecto

¡Hola Merhaba! es una aplicación Android desarrollada en Kotlin para niños de alrededor de 10 años. Permite aprender vocabulario básico en español y turco mediante categorías, traducciones y frases cortas de ejemplo.

Al abrir la aplicación se elige el idioma de la interfaz (español o turco), y todas las pantallas se muestran en ese idioma. Al seleccionar una palabra, se muestra su traducción y una frase en ambos idiomas. También permite grabar y reproducir la voz del usuario para practicar.

El vocabulario está incluido en la aplicación y funciona sin internet. La sección “Conoce Chile y Turquía” usa el endpoint público `/alpha/{code}` de countries.dev para consultar capitales y banderas.

Proyecto desarrollado para la asignatura Desarrollo de Aplicaciones Móviles de Duoc UC.

## Integrantes

* Pablo Acuña Escobar
* Eloy Contreras
* Cristóbal Cargnino

## Funcionalidades implementadas

* Selección de idioma al iniciar: toda la interfaz se adapta al español o al turco.
* Navegación entre categorías, palabras, detalle, favoritos y perfil.
* Cuatro categorías: Animales, Juguetes, Colores y Alimentos.
* Dieciséis palabras con traducciones y frases de ejemplo en español y turco.
* Pantalla de detalle adaptada al idioma elegido, incluidos los botones y los mensajes de error.
* Grabación y reproducción de voz mediante el micrófono del dispositivo.
* Solicitud de permiso del micrófono y mensajes ante permisos rechazados o errores de audio, en el idioma elegido.
* Formulario de perfil con nombre y correo, con validaciones y mensajes de error por campo.
* Almacenamiento local del perfil y de las palabras favoritas mediante Preferences DataStore.
* Opción para agregar y eliminar favoritos.
* Vibración del teléfono al agregar una palabra a favoritos (recurso nativo del dispositivo). Al quitarla no vibra.
* Animaciones en las transiciones, el detalle de palabras y otras interacciones.
* Pantalla “Conoce Chile y Turquía” con consumo de API, indicador de carga, manejo de errores y reintento.
* Organización mediante MVVM: Model, View y ViewModel.
* Gestión del estado con StateFlow, repositorio de datos remotos y lógica de dominio separada.
* Pruebas unitarias del filtrado por categoría y de las validaciones de perfil (nombre y correo).
* Nombre e ícono propios de la aplicación.

La grabación permite escuchar la voz del usuario. No traduce ni evalúa automáticamente su pronunciación.

### Permisos utilizados

* `RECORD_AUDIO`: grabar la voz del usuario para practicar la pronunciación.
* `INTERNET`: consultar banderas y capitales en “Conoce Chile y Turquía”.
* `VIBRATE`: vibrar al agregar una palabra a favoritos.

## Pasos para ejecutar

### Requisitos

* Android Studio compatible con la configuración Gradle del proyecto.
* Android SDK 37 instalado.
* Teléfono o emulador con Android 7.0 (API 24) o superior.
* Micrófono para probar la grabación.
* Teléfono físico para probar la vibración (el emulador no vibra).
* Internet durante la configuración inicial para descargar las dependencias.
* Internet en el dispositivo para consultar las banderas y capitales.

### Ejecución

1. Clonar el repositorio o descargarlo como ZIP y descomprimirlo.
2. Abrir Android Studio y seleccionar Open.
3. Elegir la carpeta principal del proyecto, donde se encuentra `settings.gradle.kts`.
4. Esperar a que finalice la sincronización de Gradle.
5. Conectar un teléfono Android con depuración USB habilitada o iniciar un emulador.
6. Seleccionar el dispositivo y la configuración `app`.
7. Presionar Run para instalar y abrir la aplicación.
8. Elegir el idioma de la aplicación (español o turco).
9. Seleccionar una categoría y una palabra para consultar su traducción.
10. Autorizar el permiso del micrófono cuando se quiera utilizar la grabación.

La aplicación abre en la selección de idioma. Desde las categorías se accede a “Conoce Chile y Turquía”, “Favoritos” y “Mi perfil”.

## Pruebas unitarias

En Android Studio, abrir la carpeta `app/src/test`, hacer clic derecho sobre la carpeta y seleccionar Run Tests. También se pueden ejecutar desde la terminal:

En macOS o Linux:

```
./gradlew :app:testDebugUnitTest
```

En Windows:

```
gradlew.bat :app:testDebugUnitTest
```

## Compilación desde la terminal

En macOS o Linux:

```
./gradlew :app:assembleDebug
```

En Windows:

```
gradlew.bat :app:assembleDebug
```
## APK firmado de entrega

Se entrega por separado el archivo `app-release.apk`, generado en modo release y firmado con la clave del equipo.

Para instalarlo:

1. Descargar o copiar el APK a un teléfono con Android 7.0 o superior.
2. Abrir el archivo y, si Android lo solicita, permitir la instalación desde esa fuente.
3. Completar la instalación y abrir ¡Hola Merhaba!

No se necesita Android Studio, el código fuente ni la contraseña de firma para utilizar la aplicación.

Si está instalada la versión de desarrollo, puede ser necesario desinstalarla porque utiliza una firma diferente. Al desinstalar se eliminan los datos locales de esa versión.

El archivo de firma `.jks` y sus contraseñas se conservan fuera del repositorio.

La optimización de release está desactivada para evitar el cierre al iniciar detectado durante las pruebas del APK firmado.

## Validación de la entrega

* Compilación y pruebas unitarias ejecutadas correctamente.
* APK firmado instalado y probado en un teléfono Honor.
* Verificados los dos idiomas, el perfil, los favoritos, la grabación, la reproducción y la vibración.
* Verificada la consulta de países con internet y el mensaje de error sin conexión.