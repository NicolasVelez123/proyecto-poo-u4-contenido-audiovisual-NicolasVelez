package tests;

import static org.junit.Assert.*;
import org.junit.Test;

import modelo.Documental;
import modelo.Investigador;

public class DocumentalTest {

    @Test
    public void testCrearDocumental() {
        Investigador inv = new Investigador("David Attenborough", "Biología");

        Documental d = new Documental("Planeta Azul", 60, "Naturaleza",
                                      "Oceanografía", inv);

        assertEquals("Planeta Azul", d.getTitulo());
        assertEquals(60, d.getDuracionEnMinutos());
        assertEquals("Naturaleza", d.getGenero());
        assertEquals("Oceanografía", d.getArea());
        assertEquals("David Attenborough", d.getInvestigador().getNombre());
    }
}
