📽️ Sistema de Gestión de Contenido Audiovisual
Proyecto Unidad 4 – Programación Orientada a Objetos

Autor: Nicolás Mateo Vélez Álvarez

📌 Descripción del Proyecto

Este sistema de gestión de contenido audiovisual permite registrar, almacenar y consultar diferentes tipos de producciones como películas, series de TV, documentales, cortometrajes y videos musicales.
El proyecto implementa principios de POO, manejo de archivos, aplicación de SOLID, patrón MVC y pruebas unitarias con JUnit.

🎯 Objetivos del Proyecto

Implementar lectura y escritura de archivos CSV para almacenamiento persistente.

Refactorizar y limpiar el código según buenas prácticas.

Aplicar los principios SOLID para mejorar mantenibilidad.

Separar responsabilidades utilizando el patrón MVC.

Realizar pruebas unitarias con JUnit.

🧱 Arquitectura del Proyecto (MVC + SOLID)

El sistema se divide en tres capas:

1. Modelo (modelo/)

Contiene las clases principales del dominio:

ContenidoAudiovisual

Pelicula

SerieDeTV

Cortometraje

Documental

VideoMusical

Actor

Temporada

Investigador

2. Vista (interfaz/)

Consola: Maneja entrada y salida por consola.

3. Controlador (servicios/)

GestorContenido: Orquesta toda la lógica del sistema.

FuenteDatos: Interfaz de persistencia (DIP).

ArchivoTexto: Implementación concreta para CSV.

📂 Estructura del Proyecto
src/
 ├── modelo/
 │   ├── Actor.java
 │   ├── ContenidoAudiovisual.java
 │   ├── Pelicula.java
 │   ├── SerieDeTV.java
 │   ├── Cortometraje.java
 │   ├── Documental.java
 │   ├── VideoMusical.java
 │   ├── Temporada.java
 │   └── Investigador.java
 │
 ├── interfaz/
 │   └── Consola.java
 │
 ├── servicios/
 │   ├── GestorContenido.java
 │   ├── FuenteDatos.java
 │   └── ArchivoTexto.java
 │
 └── app/
     └── Principal.java

🧪 Pruebas Unitarias (JUnit)

Las pruebas se encuentran en:

src/test/
 ├── PeliculaTest.java
 ├── SerieDeTVTest.java
 ├── ArchivoTextoTest.java
 └── GestorContenidoTest.java


Estas pruebas validan:

✔ Creación de objetos
✔ Agregar actores y temporadas
✔ Conversión a CSV
✔ Lectura y escritura desde archivos
✔ Búsquedas por título

🛠️ Instalación y Ejecución
1. Clonar el repositorio
git clone https://github.com/NicolasVelez123/proyecto-poo-u4

2. Importar en Eclipse

Ir a:

File → Import → Existing Java Project → Seleccionar carpeta

3. Ejecutar

Abrir:

app/Principal.java


Luego clic derecho → Run As → Java Application
