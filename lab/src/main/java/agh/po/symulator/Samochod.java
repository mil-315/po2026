package agh.po.symulator;

public class Samochod {
    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax;
    private Pozycja aktualnaPozycja;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;

    public String getModel() {
        return model;
    }
    public String getNrRejest() {
        return nrRejest;
    }
    public Samochod() {
        this.stanWlaczenia = false;
        this.nrRejest = "BRAK";
        this.model = "Nieznany";
        this.predkoscMax = 180.0;
        this.aktualnaPozycja = new Pozycja(0, 0);
        this.sprzeglo = new Sprzeglo("Standard", "C1");
        this.skrzynia = new SkrzyniaBiegow("Standard", "S5", 5, this.sprzeglo);
        this.silnik = new Silnik("Standard", "E1", 6500);
    }

    public Samochod(String model, String nrRejest) {
        this.stanWlaczenia = false;
        this.model = model;
        this.nrRejest = nrRejest;
        this.predkoscMax = 180.0;
        this.aktualnaPozycja = new Pozycja(0, 0);
        this.sprzeglo = new Sprzeglo("Standard", "C1");
        this.skrzynia = new SkrzyniaBiegow("Standard", "S5", 5, this.sprzeglo);
        this.silnik = new Silnik("Standard", "E1", 6500);
    }

    public Samochod(String model, String nrRejest, double predkoscMax, Pozycja pozycja, Silnik silnik, SkrzyniaBiegow skrzynia, Sprzeglo sprzeglo) {
        this.stanWlaczenia = false;
        this.model = model;
        this.nrRejest = nrRejest;
        this.predkoscMax = predkoscMax;
        this.aktualnaPozycja = (pozycja != null) ? pozycja : new Pozycja(0, 0);
        this.sprzeglo = (sprzeglo != null) ? sprzeglo : new Sprzeglo("Standard", "C1");
        this.skrzynia = (skrzynia != null) ? skrzynia : new SkrzyniaBiegow("Standard", "S5", 5, this.sprzeglo);
        this.silnik = (silnik != null) ? silnik : new Silnik("Standard", "E1", 6500);
    }

    public void wlacz() {
        if (silnik != null) {
            silnik.uruchom();
            stanWlaczenia = true;
        }
    }

    public void wylacz() {
        if (silnik != null) {
            silnik.zatrzymaj();
        }
        if (skrzynia != null) {
            skrzynia.aktualnyBieg = 0;
            skrzynia.aktualnePrzelozenie = 0.0;
        }
        stanWlaczenia = false;
    }

    public void jedzDo(Pozycja cel) {
        if (stanWlaczenia && cel != null && aktualnaPozycja != null) {
            double deltaX = cel.getX() - aktualnaPozycja.getX();
            double deltaY = cel.getY() - aktualnaPozycja.getY();
            aktualnaPozycja.aktualizujPozycje(deltaX, deltaY);
        }
    }

    public double getWaga() {
        double suma = 1000.0;
        if (silnik != null) suma += silnik.getWaga();
        if (skrzynia != null) suma += skrzynia.getWaga();
        if (sprzeglo != null) suma += sprzeglo.getWaga();
        return suma;
    }
    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }
    public double getAktPredkosc() {
        if (!stanWlaczenia || skrzynia == null || skrzynia.getAktBieg() == 0 || silnik == null) {
            return 0.0;
        }
        double predkosc = (silnik.getObroty() / 100.0) * skrzynia.getAktPrzelozenie();
        return Math.min(predkoscMax, predkosc);
    }

    public Pozycja getPozycja() {
        return aktualnaPozycja;
    }

    public String getAktPozycja() {
        return aktualnaPozycja != null ? aktualnaPozycja.getPozycja() : "(0.0, 0.0)";
    }

    public Silnik getSilnik() {
        return silnik;
    }
    public void wypiszStan() {
        System.out.println("Model: " + model + " | Włączony: " + stanWlaczenia +
                " | Obroty: " + (silnik != null ? silnik.getObroty() : 0) +
                " | Bieg: " + (skrzynia != null ? skrzynia.getAktBieg() : 0) +
                " | Sprzęgło wciśnięte: " + (sprzeglo != null && sprzeglo.isWcisniete()) +
                " | Prędkość: " + getAktPredkosc() +
                " | Pozycja: " + getAktPozycja());
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }
}
