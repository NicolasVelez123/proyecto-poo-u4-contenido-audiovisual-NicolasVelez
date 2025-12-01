package modelo;

/**
 * Representa un documental con un área de estudio y un investigador asociado.
 */
public class Documental extends ContenidoAudiovisual {

    private String area;
    private Investigador investigador;

    public Documental(String titulo, int duracionEnMinutos, String genero,
                      String area, Investigador investigador) {
        super(titulo, duracionEnMinutos, genero);
        this.area = area;
        this.investigador = investigador;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public Investigador getInvestigador() {
        return investigador;
    }

    public void setInvestigador(Investigador investigador) {
        this.investigador = investigador;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Documental:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Área de estudio: " + area);
        if (investigador != null) {
            System.out.println("Investigador: " + investigador.getNombre()
                    + " (" + investigador.getEspecialidad() + ")");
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
          .append(getArea());

        if (investigador != null) {
            sb.append(",")
              .append(investigador.getNombre()).append(",")
              .append(investigador.getEspecialidad());
        }

        return sb.toString();
    }
}
