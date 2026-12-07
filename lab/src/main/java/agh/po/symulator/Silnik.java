package agh.po.symulator;

public class Silnik extends Komponent{
    int maxObroty;
    int obroty;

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

    public int uruchom() {
        obroty = 1500;
        return obroty;
    }

    public int zatrzymaj() {
        obroty = 0;
        return obroty;
    }

    public void zwiekszObroty(int zmiana) {
        if (obroty > 0 && zmiana > 0) {
            obroty = Math.min(maxObroty, obroty + zmiana);
        }
    }

    public void zmniejszObroty(int zmiana) {
        if (obroty > 0 && zmiana > 0) {
            obroty = Math.max(800, obroty - zmiana);
        }
    }

    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }

}
