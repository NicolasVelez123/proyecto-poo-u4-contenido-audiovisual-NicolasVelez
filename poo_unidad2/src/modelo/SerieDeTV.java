package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una serie de TV, compuesta por una o varias temporadas.
 */
public class SerieDeTV extends ContenidoAudiovisual {

    private List<Temporada> temporadas;

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero) {
        super(titulo, duracionEnMinutos, genero);
        this.temporadas = new ArrayList<>();
    }

    public void agregarTemporada(Temporada temporada) {
        temporadas.add(temporada);
    }

    public List<Temporada> getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(List<Temporada> temporadas) {
        this.temporadas = temporadas;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la Serie de TV:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración promedio por capítulo: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Temporadas:");
        for (Temporada t : temporadas) {
            System.out.println(" - Temporada " + t.getNumTempo() +
                               " | Capítulos: " + t.getNumCapitulos());
        }
        System.out.println();
    }

    @Override
    public String toCSV() {
        StringBuilder sb = new StringBuilder();

        sb.append(getId()).append(",")
          .append(getTitulo()).append(",")
          .append(getDuracionEnMinutos()).append(",")
          .append(getGenero());

        for (Temporada t : temporadas) {
            sb.append(",T")
              .append(t.getNumTempo())
              .append("-")
              .append(t.getNumCapitulos());
        }

        return sb.toString();
    }
}
