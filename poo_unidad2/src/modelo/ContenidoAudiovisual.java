package modelo;

/**
 * Clase base abstracta para cualquier contenido audiovisual.
 * Implementa atributos comunes y define el contrato para mostrar detalles
 * y para convertir el objeto a formato CSV.
 */
public abstract class ContenidoAudiovisual {

    private int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;

    public ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
        this.titulo = titulo;
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero;
    }

    // ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Título
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Duración
    public int getDuracionEnMinutos() {
        return duracionEnMinutos;
    }

    public void setDuracionEnMinutos(int duracionEnMinutos) {
        this.duracionEnMinutos = duracionEnMinutos;
    }

    // Género
    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    /**
     * Muestra por consola los detalles del contenido.
     */
    public abstract void mostrarDetalles();

    /**
     * Convierte el contenido a una línea CSV.
     */
    public abstract String toCSV();
}

