package tests;

import static org.junit.Assert.*;
import org.junit.Test;

import modelo.VideoMusical;

public class VideoMusicalTest {

    @Test
    public void testCrearVideoMusical() {
        VideoMusical v = new VideoMusical("Numb", 4, "Rock", "Linkin Park", "Meteora");

        assertEquals("Numb", v.getTitulo());
        assertEquals(4, v.getDuracionEnMinutos());
        assertEquals("Rock", v.getGenero());
        assertEquals("Linkin Park", v.getArtista());
        assertEquals("Meteora", v.getAlbum());
    }

    @Test
    public void testToCSV() {
        VideoMusical v = new VideoMusical("Numb", 4, "Rock", "Linkin Park", "Meteora");
        v.setId(1);

        String csv = v.toCSV();

        assertTrue(csv.startsWith("1,Numb,4,Rock,Linkin Park,Meteora"));
    }
}
