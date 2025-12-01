package servicios;


import java.util.ArrayList;
import java.util.List;

import interfaz.ConsolaUI;
import modelo.Actor;
import modelo.ContenidoAudiovisual;
import modelo.Cortometraje;
import modelo.Documental;
import modelo.Investigador;
import modelo.Pelicula;
import modelo.SerieDeTV;
import modelo.Temporada;
import modelo.VideoMusical;

/**
 * Clase principal del flujo de la aplicación.
 * Coordina la interacción entre la interfaz (vista) y el modelo,
 * utilizando una FuenteDatos para persistencia (aplica MVC + DIP).
 */
public class GestorContenido {

    private final List<ContenidoAudiovisual> contenidos;
    private final ConsolaUI ui;
    private final FuenteDatos fuenteDatos;

    public GestorContenido(ConsolaUI ui, FuenteDatos fuenteDatos) {
        this.ui = ui;
        this.fuenteDatos = fuenteDatos;
        this.contenidos = new ArrayList<>();
    }

    public void iniciar() {
        boolean seguir = true;

        while (seguir) {
            String opcion = ui.mostrarMenuPrincipalYLeerOpcion();

            switch (opcion) {
                case "1" -> listarDesdeArchivo();
                case "2" -> buscarPorTitulo();
                case "3" -> menuRegistroContenido();
                case "4" -> {
                    ui.mostrarMensaje("Saliendo del sistema... ¡Hasta luego!");
                    seguir = false;
                }
                default -> ui.mostrarMensaje("Opción inválida, intente nuevamente.");
            }
        }
    }

    private void listarDesdeArchivo() {
        List<String> lineas = fuenteDatos.leerTodo();
        ui.mostrarListaDeLineas("Contenido almacenado", lineas);
    }

    private void buscarPorTitulo() {
        String titulo = ui.leerLinea("Ingrese el título a buscar: ");
        List<String> resultados = fuenteDatos.buscarPorTitulo(titulo);
        ui.mostrarListaDeLineas("Coincidencias", resultados);
    }

    private void menuRegistroContenido() {
        boolean repetir = true;

        while (repetir) {
            String opcion = ui.mostrarSubMenuYLeerOpcion();

            switch (opcion) {
                case "1" -> registrarPelicula();
                case "2" -> registrarSerieTv();
                case "3" -> registrarCortometraje();
                case "4" -> registrarDocumental();
                case "5" -> registrarVideoMusical();
                case "6" -> repetir = false;
                default -> ui.mostrarMensaje("Opción inválida.");
            }
        }
    }

    private void registrarPelicula() {
        int id = fuenteDatos.obtenerSiguienteId();
        ui.mostrarMensaje("\n=== Registro de Película ===");

        String titulo = ui.leerLinea("Título: ");
        int duracion = Integer.parseInt(ui.leerLinea("Duración (minutos): "));
        String genero = ui.leerLinea("Género: ");
        String estudio = ui.leerLinea("Estudio: ");

        Pelicula pelicula = new Pelicula(titulo, duracion, genero, estudio);
        pelicula.setId(id);

        boolean agregarMasActores = true;
        while (agregarMasActores) {
            ui.mostrarMensaje("\n-- Registro de actor --");
            String nomAct = ui.leerLinea("Nombre: ");
            int edad = Integer.parseInt(ui.leerLinea("Edad: "));
            String nacionalidad = ui.leerLinea("Nacionalidad: ");

            pelicula.agregarActor(new Actor(nomAct, edad, nacionalidad));

            String opcion = ui.leerLinea("¿Desea agregar otro actor? (y/n): ").trim().toLowerCase();
            if (opcion.equals("n")) {
                agregarMasActores = false;
            }
        }

        contenidos.add(pelicula);
        fuenteDatos.guardar(pelicula);
        ui.mostrarMensaje("Película registrada correctamente.\n");
    }

    private void registrarSerieTv() {
        int id = fuenteDatos.obtenerSiguienteId();
        ui.mostrarMensaje("\n=== Registro de Serie de TV ===");

        String titulo = ui.leerLinea("Título: ");
        int duracion = Integer.parseInt(ui.leerLinea("Duración promedio por capítulo (minutos): "));
        String genero = ui.leerLinea("Género: ");

        SerieDeTV serie = new SerieDeTV(titulo, duracion, genero);
        serie.setId(id);

        boolean agregarMas = true;
        while (agregarMas) {
            ui.mostrarMensaje("\n-- Registro de temporada --");
            int numTempo = Integer.parseInt(ui.leerLinea("Número de temporada: "));
            int numCapitulos = Integer.parseInt(ui.leerLinea("Número de capítulos: "));

            serie.agregarTemporada(new Temporada(numTempo, numCapitulos));

            String op = ui.leerLinea("¿Desea agregar otra temporada? (y/n): ").trim().toLowerCase();
            if (op.equals("n")) {
                agregarMas = false;
            }
        }

        contenidos.add(serie);
        fuenteDatos.guardar(serie);
        ui.mostrarMensaje("Serie de TV registrada correctamente.\n");
    }

    private void registrarCortometraje() {
        int id = fuenteDatos.obtenerSiguienteId();
        ui.mostrarMensaje("\n=== Registro de Cortometraje ===");

        String titulo = ui.leerLinea("Título: ");
        int duracion = Integer.parseInt(ui.leerLinea("Duración (minutos): "));
        String genero = ui.leerLinea("Género: ");
        String pais = ui.leerLinea("País de origen: ");
        String idioma = ui.leerLinea("Idioma: ");
        String director = ui.leerLinea("Director: ");

        Cortometraje corto = new Cortometraje(titulo, duracion, genero, pais, idioma, director);
        corto.setId(id);

        boolean agregarMas = true;
        while (agregarMas) {
            ui.mostrarMensaje("\n-- Registro de actor del cortometraje --");
            String nomAct = ui.leerLinea("Nombre: ");
            int edad = Integer.parseInt(ui.leerLinea("Edad: "));
            String nacionalidad = ui.leerLinea("Nacionalidad: ");

            corto.agregarActor(new Actor(nomAct, edad, nacionalidad));

            String op = ui.leerLinea("¿Desea agregar otro actor? (y/n): ").trim().toLowerCase();
            if (op.equals("n")) {
                agregarMas = false;
            }
        }

        contenidos.add(corto);
        fuenteDatos.guardar(corto);
        ui.mostrarMensaje("Cortometraje registrado correctamente.\n");
    }

    private void registrarDocumental() {
        int id = fuenteDatos.obtenerSiguienteId();
        ui.mostrarMensaje("\n=== Registro de Documental ===");

        String titulo = ui.leerLinea("Título: ");
        int duracion = Integer.parseInt(ui.leerLinea("Duración (minutos): "));
        String genero = ui.leerLinea("Género: ");
        String area = ui.leerLinea("Área de estudio: ");
        String nomInv = ui.leerLinea("Nombre del investigador: ");
        String especialidad = ui.leerLinea("Especialidad del investigador: ");

        Investigador inv = new Investigador(nomInv, especialidad);
        Documental doc = new Documental(titulo, duracion, genero, area, inv);
        doc.setId(id);

        contenidos.add(doc);
        fuenteDatos.guardar(doc);
        ui.mostrarMensaje("Documental registrado correctamente.\n");
    }

    private void registrarVideoMusical() {
        int id = fuenteDatos.obtenerSiguienteId();
        ui.mostrarMensaje("\n=== Registro de Video Musical ===");

        String titulo = ui.leerLinea("Título: ");
        int duracion = Integer.parseInt(ui.leerLinea("Duración (minutos): "));
        String genero = ui.leerLinea("Género: ");
        String artista = ui.leerLinea("Artista: ");
        String album = ui.leerLinea("Nombre del álbum: ");

        VideoMusical video = new VideoMusical(titulo, duracion, genero, artista, album);
        video.setId(id);

        contenidos.add(video);
        fuenteDatos.guardar(video);
        ui.mostrarMensaje("Video musical registrado correctamente.\n");
    }
}
