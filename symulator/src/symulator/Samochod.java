package symulator;

public class Samochod {
    Silnik silnik;
    SkrzyniaBiegow skrzynia;

    public Samochod(String producent, String model){

    }
    public void wlacz(){
        silnik.uruchom();
    }
    void wylacz(){
        silnik.zatrzymaj();
        skrzynia.aktualnyBieg = 0;
    }
}
