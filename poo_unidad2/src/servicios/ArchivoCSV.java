package servicios;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import modelo.ContenidoAudiovisual;

/**
 * Implementación de persistencia usando archivos CSV.
 * Se usa a través de la interfaz FuenteDatos (DIP).
 */
public class ArchivoCSV implements FuenteDatos {

    // <<=== ESTE ES EL CAMPO QUE TE FALTABA
    private final String ruta;

    public ArchivoCSV(String ruta) {
        this.ruta = ruta;
        crearArchivoSiNoExiste();
    }

    // Crea el archivo y la carpeta (si no existen)
    private void crearArchivoSiNoExiste() {
        try {
            File archivo = new File(ruta);
            File carpeta = archivo.getParentFile();
            if (carpeta != null && !carpeta.exists()) {
                carpeta.mkdirs();
            }
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            System.err.println("No se pudo crear el archivo: " + e.getMessage());
        }
    }

    @Override
    public void guardar(ContenidoAudiovisual contenido) {
        if (contenido == null) return;

        try (FileWriter writer = new FileWriter(ruta, true)) {
            writer.write(contenido.toCSV());
            writer.write(System.lineSeparator());
        } catch (IOException e) {
            System.err.println("Error al guardar contenido: " + e.getMessage());
        }
    }

    @Override
    public List<String> leerTodo() {
        List<String> lineas = new ArrayList<>();

        File archivo = new File(ruta);

        // Si el archivo no existe aún, lo creamos y devolvemos lista vacía
        try {
            if (!archivo.exists()) {
                crearArchivoSiNoExiste();
                return lineas;
            }
        } catch (Exception e) {
            System.err.println("No se pudo asegurar la existencia del archivo: " + e.getMessage());
            return lineas;
        }

        // Si existe, lo leemos normalmente
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo archivo existente: " + e.getMessage());
        }

        return lineas;
    }

    @Override
    public List<String> buscarPorTitulo(String titulo) {
        List<String> coincidencias = new ArrayList<>();
        if (titulo == null || titulo.isBlank()) return coincidencias;

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty() &&
                    linea.toLowerCase().contains(titulo.toLowerCase())) {
                    coincidencias.add(linea);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al buscar por título: " + e.getMessage());
        }

        return coincidencias;
    }

    @Override
    public int obtenerSiguienteId() {
        int maxId = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;

                String[] datos = linea.split(",");
                if (datos.length == 0) continue;

                try {
                    int id = Integer.parseInt(datos[0].trim());
                    if (id > maxId) {
                        maxId = id;
                    }
                } catch (NumberFormatException e) {
                    // ignorar líneas raras
                }
            }
        } catch (IOException e) {
            // si no existe todavía, el siguiente ID es 1
            return maxId + 1;
        }

        return maxId + 1;
    }
}

