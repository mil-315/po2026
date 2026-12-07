package agh.po.symulator;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło", "Valeo", "V10", 8.5, 450.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Skrzynia", "Getrag", "G6", 45.0, 2200.0, 6, sprzeglo);
        Silnik silnik = new Silnik("Silnik", "Mazda", "Skyactiv", 120.0, 5500.0, 6500);
        Pozycja start = new Pozycja(0.0, 0.0);

        Samochod samochod = new Samochod("Mazda 2", "KR 12345", 190.0, start, silnik, skrzynia, sprzeglo);

        samochod.wlacz();
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();
        silnik.zwiekszObroty(1500);
        samochod.jedzDo(new Pozycja(12.5, 8.0));
        samochod.wypiszStan();

        sprzeglo.wcisnij();
        skrzynia.zmniejszBieg();
        sprzeglo.zwolnij();
        samochod.wylacz();
        samochod.wypiszStan();
    }
}
