package symulator;

public class Sprzeglo extends Komponent{
    boolean stansprzegla;

    public Sprzeglo(String producent, String model){
        super(producent, model);
    }
    void wcisnij(){
        stansprzegla = true;
    }
    void zwolnij(){
        stansprzegla = false;
    }
}
