package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un cortometraje con reparto de actores.
 */
public class Cortometraje extends ContenidoAudiovisual {

    private String paisOrigen;
    private String idioma;
    private String director;
    private List<Actor> actores;

    public Cortometraje(String titulo, int duracionEnMinutos, String genero,
                        String paisOrigen, String idioma, String director) {
        super(titulo, duracionEnMinutos, genero);
        this.paisOrigen = paisOrigen;
        this.idioma = idioma;
        this.director = director;
        this.actores = new ArrayList<>();
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public void agregarActor(Actor actor) {
        actores.add(actor);
    }

    public List<Actor> getActores() {
        return actores;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Cortometraje:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Director: " + director);
        System.out.println("País de origen: " + paisOrigen);
        System.out.println("Idioma: " + idioma);
        System.out.println("Reparto:");
        for (Actor actor : actores) {
            System.out.println(" - " + actor.getNombre() + " (" +
                    actor.getNacionalidad() + "), Edad: " + actor.getEdad());
        }
        System.out.println();
    }

    @Override
    public String toCSV() {
        StringBuilder sb = new StringBuilder();

        sb.append(getId()).append(",")
          .append(getTitulo()).append(",")
          .append(getDuracionEnMinutos()).append(",")
          .append(getGenero()).append(",")
          .append(getDirector()).append(",")
          .append(getPaisOrigen()).append(",")
          .append(getIdioma());

        for (Actor actor : actores) {
            sb.append(",")
              .append(actor.getNombre()).append(",")
              .append(actor.getNacionalidad()).append(",")
              .append(actor.getEdad());
        }

        return sb.toString();
    }
}
