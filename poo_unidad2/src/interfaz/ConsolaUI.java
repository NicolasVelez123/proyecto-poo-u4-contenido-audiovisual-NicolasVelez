package interfaz;

import java.util.List;
import java.util.Scanner;

/**
 * Vista de consola encargada de interactuar con el usuario.
 * No contiene lógica de negocio, solo entrada y salida.
 */
public class ConsolaUI {

    private final Scanner scanner = new Scanner(System.in);

    public String mostrarMenuPrincipalYLeerOpcion() {
		System.out.println("    █████      █████      █████     ");
		System.out.println("    ██         ██         ██ ██     ");
	    System.out.println("    █████      ██         ██ ██     ");
	    System.out.println("       ██      ██         █████     ");
	    System.out.println("    █████  ██  █████  ██  ██ ██  ██ ");
        System.out.println("");
        System.out.println("  SISTEMA DE CONTENIDO AUDIOVISUAL");
        System.out.println("-------------------------------------");
        System.out.println("");
        System.out.println("");
        System.out.println("     ¿Qué desea hacer primero?");
        System.out.println("");
        System.out.println("1. Visualizar contenido audiovisual");
        System.out.println("2. Realizar una busqueda por titulo");
        System.out.println("3. Cargar nuevo contenido");
        System.out.println("4. Salir");
        System.out.print("Escriba: ");

        return scanner.nextLine().trim();
    }

    public String mostrarSubMenuYLeerOpcion() {
        System.out.println("\n¿Qué desea cargar?");
        System.out.println("1. Película");
        System.out.println("2. Serie de TV");
        System.out.println("3. Cortometraje");
        System.out.println("4. Documental");
        System.out.println("5. Video musical");
        System.out.println("6. Volver al menú principal");
        System.out.print("Ingrese la opción: ");

        return scanner.nextLine().trim();
    }

    public String leerLinea(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarListaDeLineas(String titulo, List<String> lineas) {
        System.out.println("\n=== " + titulo + " ===");
        if (lineas == null || lineas.isEmpty()) {
            System.out.println("No hay datos.\n");
            return;
        }
        for (String l : lineas) {
            System.out.println(l);
        }
        System.out.println();
    }
}
