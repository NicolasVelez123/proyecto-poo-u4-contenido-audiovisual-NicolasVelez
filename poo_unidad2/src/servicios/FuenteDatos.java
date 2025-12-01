package servicios;

import java.util.List;
import modelo.ContenidoAudiovisual;

/**
 * Define las operaciones de persistencia para el contenido audiovisual.
 * Aplica DIP: el resto del sistema depende de esta interfaz y no de una implementación concreta.
 */
public interface FuenteDatos {

    void guardar(ContenidoAudiovisual contenido);

    List<String> leerTodo();

    List<String> buscarPorTitulo(String titulo);

    int obtenerSiguienteId();
}

