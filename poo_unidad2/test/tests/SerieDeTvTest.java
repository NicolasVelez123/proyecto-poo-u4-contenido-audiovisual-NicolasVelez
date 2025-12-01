package tests;

import static org.junit.Assert.*;
import org.junit.Test;

import modelo.SerieDeTV;
import modelo.Temporada;

public class SerieDeTvTest {

    @Test
    public void testCrearSerie() {
        SerieDeTV s = new SerieDeTV("Breaking Bad", 50, "Drama");

        assertEquals("Breaking Bad", s.getTitulo());
        assertEquals(50, s.getDuracionEnMinutos());
        assertEquals("Drama", s.getGenero());
    }

    @Test
    public void testAgregarTemporada() {
        SerieDeTV s = new SerieDeTV("Breaking Bad", 50, "Drama");
        Temporada t = new Temporada(1, 7);

        s.agregarTemporada(t);

        assertEquals(1, s.getTemporadas().size());
        assertEquals(1, s.getTemporadas().get(0).getNumTempo());
        assertEquals(7, s.getTemporadas().get(0).getNumCapitulos());
    }
}
