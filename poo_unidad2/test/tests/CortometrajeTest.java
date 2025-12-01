package tests;

import static org.junit.Assert.*;
import org.junit.Test;

import modelo.Cortometraje;
import modelo.Actor;

public class CortometrajeTest {

    @Test
    public void testCrearCortometraje() {
        Cortometraje c = new Cortometraje("Luna Roja", 20, "Drama", 
                                          "México", "Español", "Carlos Ruiz");

        assertEquals("Luna Roja", c.getTitulo());
        assertEquals(20, c.getDuracionEnMinutos());
        assertEquals("Drama", c.getGenero());
        assertEquals("México", c.getPaisOrigen());
        assertEquals("Español", c.getIdioma());
        assertEquals("Carlos Ruiz", c.getDirector());
    }

    @Test
    public void testAgregarActor() {
        Cortometraje c = new Cortometraje("Luna Roja", 20, "Drama", "México", "Español", "Carlos Ruiz");
        Actor a = new Actor("Ana Pérez", 30, "México");

        c.agregarActor(a);

        assertEquals(1, c.getActores().size());
        assertEquals("Ana Pérez", c.getActores().get(0).getNombre());
    }
}
