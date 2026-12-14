package agh.po.symulator;

public class testSymulatora {
    public static void main(String[] args) throws Exception {
        Samochod samochod = new Samochod();

        Pozycja poz = new Pozycja(1.0, 2.0);
        Sprzeglo sprz = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrz = new SkrzyniaBiegow("Getrag", "G6", 6, sprz);
        Silnik sil = new Silnik("Bosch", "B2", 7000);
        Samochod autoZlozone = new Samochod("A3", "KR55555", 220.0, poz, sil, skrz, sprz);

        samochod.wlacz();
        autoZlozone.wlacz();

        autoZlozone.getSprzeglo().wcisnij();
        skrz.zwiekszBieg();
        skrz.zwiekszBieg();
        skrz.zmniejszBieg();
        autoZlozone.getSprzeglo().zwolnij();

        samochod.wypiszStan();
        autoZlozone.wypiszStan();
    }
}
