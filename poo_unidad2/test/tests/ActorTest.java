package tests;

import static org.junit.Assert.*;
import org.junit.Test;
import modelo.Actor;

public class ActorTest {

    @Test
    public void testCrearActor() {
        Actor a = new Actor("Tom Cruise", 60, "EEUU");

        assertEquals("Tom Cruise", a.getNombre());
        assertEquals(60, a.getEdad());
        assertEquals("EEUU", a.getNacionalidad());
    }

    @Test
    public void testSetters() {
        Actor a = new Actor("X", 0, "X");

        a.setNombre("Robert");
        a.setEdad(45);
        a.setNacionalidad("Canadá");

        assertEquals("Robert", a.getNombre());
        assertEquals(45, a.getEdad());
        assertEquals("Canadá", a.getNacionalidad());
    }
}
