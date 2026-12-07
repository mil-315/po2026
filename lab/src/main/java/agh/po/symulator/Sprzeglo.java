package agh.po.symulator;

public class Sprzeglo extends Komponent{
    boolean stanSprzegla;

    public Sprzeglo(String producent, String model) {
        super(producent, model);
        this.stanSprzegla = false;
    }

    public Sprzeglo(String nazwa, String producent, String model, double waga, double cena) {
        super(nazwa, producent, model, waga, cena);
        this.stanSprzegla = false;
    }

    public void wcisnij() {
        stanSprzegla = true;
    }

    public void zwolnij() {
        stanSprzegla = false;
    }

    public boolean isWcisniete() {
        return stanSprzegla;
    }
}
