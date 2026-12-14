package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public void przemiesc(double dt, double v, Pozycja cel) {
        if (cel == null || dt <= 0.0 || v <= 0.0) {
            return;
        }

        double dx = cel.getX() - this.x;
        double dy = cel.getY() - this.y;
        double odleglosc = Math.hypot(dx, dy);

        if (odleglosc <= 1e-9) {
            this.x = cel.getX();
            this.y = cel.getY();
            return;
        }

        double krok = v * dt;

        if (krok >= odleglosc) {
            this.x = cel.getX();
            this.y = cel.getY();
        } else {
            this.x += (dx / odleglosc) * krok;
            this.y += (dy / odleglosc) * krok;
        }
    }

    public String getPozycja() {
        return "(" + x + ", " + y + ")";
    }
}