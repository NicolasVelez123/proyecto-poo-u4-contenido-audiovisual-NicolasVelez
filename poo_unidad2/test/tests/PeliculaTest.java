package tests;

import static org.junit.Assert.*;
import org.junit.Test;

import modelo.Actor;
import modelo.Pelicula;

public class PeliculaTest {

    @Test
    public void testCrearPelicula() {
        Pelicula p = new Pelicula("Matrix", 120, "Sci-Fi", "Warner");
        
        assertEquals("Matrix", p.getTitulo());
        assertEquals(120, p.getDuracionEnMinutos());
        assertEquals("Sci-Fi", p.getGenero());
        assertEquals("Warner", p.getEstudio());
    }
    
    @Test
    public void testAgregarActor() {
        Pelicula p = new Pelicula("Matrix", 120, "Sci-Fi", "Warner");
        Actor a = new Actor("Keanu Reeves", 56, "Canadá");

        p.agregarActor(a);

        assertEquals(1, p.getActores().size());
        assertEquals("Keanu Reeves", p.getActores().get(0).getNombre());
    }
    
    @Test
    public void testToCSV() {
        Pelicula p = new Pelicula("Matrix", 120, "Sci-Fi", "Warner");
        p.setId(1);

        String csv = p.toCSV();
        assertTrue(csv.startsWith("1,Matrix,120,Sci-Fi,Warner"));
    }
}
