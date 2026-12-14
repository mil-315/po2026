package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class PozycjaTest {
    @Test
    public void testPrzemiescWStroneCelu() {
        Pozycja pozycja = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(3.0, 4.0);

        pozycja.przemiesc(0.1, 10.0, cel);

        assertEquals(0.6, pozycja.getX(), 0.0001);
        assertEquals(0.8, pozycja.getY(), 0.0001);
    }

    @Test
    public void testNiePrzeskakujeCeluIZatrzymujeSieWCelu() {
        Pozycja pozycja = new Pozycja(2.5, 0.0);
        Pozycja cel = new Pozycja(3.0, 0.0);

        // Odległość wynosi 0.5, a krok wynosi 10.0 * 0.5 = 5.0 -> nie może przeskoczyć
        pozycja.przemiesc(0.5, 10.0, cel);
        assertEquals(3.0, pozycja.getX(), 0.0001);
        assertEquals(0.0, pozycja.getY(), 0.0001);

        // Kolejne wywołanie, gdy już jest w celu -> zostaje w celu
        pozycja.przemiesc(0.1, 10.0, cel);
        assertEquals(3.0, pozycja.getX(), 0.0001);
    }
}
