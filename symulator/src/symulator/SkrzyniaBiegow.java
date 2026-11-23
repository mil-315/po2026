package symulator;

public class SkrzyniaBiegow extends Komponent{
    int aktualnyBieg;
    int iloscBiegow;
    Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String producent, String model){
        super(producent, model);
    }

    void zwiekrzBieg(){
        if (aktualnyBieg < iloscBiegow && sprzeglo.stansprzegla){
            aktualnyBieg ++;
        }
    }
    void zmniejszBieg(){
        if (aktualnyBieg > 0 && sprzeglo.stansprzegla){
            aktualnyBieg --;
        }
    }

}
