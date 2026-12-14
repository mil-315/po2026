package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    int aktualnyBieg;
    int iloscBiegow;
    double aktualnePrzelozenie;
    Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model);
        setIloscBiegow(iloscBiegow);
        this.aktualnyBieg = 0;
        this.aktualnePrzelozenie = 0.0;
        this.sprzeglo = sprzeglo;
    }

    public SkrzyniaBiegow(String nazwa, String producent, String model, double waga, double cena, int iloscBiegow, Sprzeglo sprzeglo) {
        super(nazwa, producent, model, waga, cena);
        setIloscBiegow(iloscBiegow);
        this.aktualnyBieg = 0;
        this.aktualnePrzelozenie = 0.0;
        this.sprzeglo = sprzeglo;
    }

    private void przeliczPrzelozenie() {
        if (aktualnyBieg == 0) {
            aktualnePrzelozenie = 0.0;
        } else {
            aktualnePrzelozenie = 3.6 - (aktualnyBieg - 1) * 0.5;
        }
    }

    public void zwiekszBieg() throws Exception {
        if (sprzeglo == null || !sprzeglo.stanSprzegla) {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
            przeliczPrzelozenie();
        }
    }

    public void zmniejszBieg() throws Exception {
        if (sprzeglo == null || !sprzeglo.stanSprzegla) {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła");
        }
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
            przeliczPrzelozenie();
        }
    }

    public int getAktBieg() {
        return aktualnyBieg;
    }

    public double getAktPrzelozenie() {
        return aktualnePrzelozenie;
    }

    public int getIloscBiegow() {
        return iloscBiegow;
    }

    public void setIloscBiegow(int iloscBiegow) {
        if (iloscBiegow > 0) {
            this.iloscBiegow = iloscBiegow;
        } else {
            this.iloscBiegow = 5;
        }
    }
}