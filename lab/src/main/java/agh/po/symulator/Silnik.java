package agh.po.symulator;

public class Silnik extends Komponent {
    int maxObroty;
    int obroty;

    public Silnik(String producent, String model) {
        super(producent, model);
        this.maxObroty = 5000;
        this.obroty = 0;
    }

    public Silnik(String producent, String model, int maxObroty) {
        super(producent, model);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public Silnik(String nazwa, String producent, String model, double waga, double cena, int maxObroty) {
        super(nazwa, producent, model, waga, cena);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public void uruchom() {
        this.obroty = 800;
    }

    public void zatrzymaj() {
        this.obroty = 0;
    }

    public void zwiekszObroty() {
        if (this.obroty > 0) {
            this.obroty = Math.min(this.maxObroty, this.obroty + 100);
        }
    }

    public void zmniejszObroty() {
        if (this.obroty > 0) {
            this.obroty = Math.max(800, this.obroty - 100);
        }
    }

    public int getObroty() {
        return this.obroty;
    }

    public int getMaxObroty() {
        return this.maxObroty;
    }
}