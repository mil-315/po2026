package agh.po.symulator;

public abstract class Komponent {
    protected String nazwa;
    protected String producent;
    protected String model;
    protected double waga;
    protected double cena;

    public Komponent(String producent, String model) {
        this.producent = producent;
        this.model = model;
        this.nazwa = producent + " " + model;
    }

    public Komponent(String nazwa, String producent, String model, double waga, double cena) {
        this.nazwa = nazwa;
        this.producent = producent;
        this.model = model;
        this.waga = waga;
        this.cena = cena;
    }

    public String getNazwa() {
        return nazwa;
    }

    public String getProducent() {
        return producent;
    }

    public String getModel() {
        return model;
    }

    public double getWaga() {
        return waga;
    }

    public double getCena() {
        return cena;
    }
}
