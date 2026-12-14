package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class SilnikTest {
    @Test
    public void testUruchomIZwiekszanieDoMax() {
        Silnik silnik = new Silnik("Bosch", "B2", 950);

        silnik.uruchom();
        assertEquals(800, silnik.getObroty());

        silnik.zwiekszObroty();
        assertEquals(900, silnik.getObroty());

        silnik.zwiekszObroty();
        assertEquals(950, silnik.getObroty());

        silnik.zwiekszObroty();
        assertEquals(950, silnik.getObroty());
    }

    @Test
    public void testZmniejszIZatrzymaj() {
        Silnik silnik = new Silnik("Bosch", "B2", 5000);

        silnik.uruchom();
        silnik.zmniejszObroty();
        assertEquals(800, silnik.getObroty());

        silnik.zatrzymaj();
        assertEquals(0, silnik.getObroty());
    }
}
