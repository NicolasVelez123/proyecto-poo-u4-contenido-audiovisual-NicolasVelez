package interfaz;


import servicios.ArchivoCSV;
import servicios.FuenteDatos;
import servicios.GestorContenido;

/**
 * Punto de entrada de la aplicación.
 * Configura la vista, la fuente de datos y lanza el gestor principal.
 */
public class PruebaAudioVisual {

    public static void main(String[] args) {
        ConsolaUI ui = new ConsolaUI();
        FuenteDatos fuente = new ArchivoCSV("DatosAudioVisuales.csv");
        GestorContenido gestor = new GestorContenido(ui, fuente);

        gestor.iniciar();
    }
}
