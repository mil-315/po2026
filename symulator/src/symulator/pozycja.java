package symulator;

public abstract class pozycja {
    double x;
    double y;

    public pozycja(double x, double y){
        this.x = x;
        this.y =y;
    }

    public abstract String getPozycja();

    void aktualizujPozycje(double deltaX, double deltaY){
        this.x += deltaX;
        this.y += deltaY;
    }
}
