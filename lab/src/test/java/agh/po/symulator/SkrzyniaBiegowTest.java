package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class SkrzyniaBiegowTest {
    @Test
    public void testZmianaBiegowIZakresPrzySprzegle() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Getrag", "G6", 2, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getAktBieg());

        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktBieg());

        // Nie wyjdzie powyżej iloscBiegow (2)
        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktBieg());

        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktBieg());
    }

    @Test(expected = Exception.class)
    public void testZwiekszBiegBezSprzeglaRzucaWyjatek() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Getrag", "G6", 6, sprzeglo);

        skrzynia.zwiekszBieg();
    }

    @Test(expected = Exception.class)
    public void testZmniejszBiegBezSprzeglaRzucaWyjatek() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Getrag", "G6", 6, sprzeglo);

        skrzynia.zmniejszBieg();
    }
}
