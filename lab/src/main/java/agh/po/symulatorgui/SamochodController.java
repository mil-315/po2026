package agh.po.symulatorgui;

import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {

    private Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło", "Valeo", "V10", 8.5, 450.0);
    private SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Skrzynia", "Getrag", "G6", 45.0, 2200.0, 6, sprzeglo);
    private Silnik silnik = new Silnik("Silnik", "Mazda", "Skyactiv", 120.0, 5500.0, 5000);
    private Pozycja pozycja = new Pozycja(0.0, 0.0);
    private Samochod samochod = new Samochod("Mazda 2", "KR 12345", 190.0, pozycja, silnik, skrzynia, sprzeglo);

    // Górny pasek
    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button removeCarButton;

    // Sekcja Samochód
    @FXML private TextField modelTextField;
    @FXML private TextField plateTextField;
    @FXML private TextField carWeightTextField;
    @FXML private TextField speedTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    // Sekcja Skrzynia Biegów
    @FXML private TextField gearboxNameTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;

    // Sekcja Silnik
    @FXML private TextField engineNameTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField rpmTextField;
    @FXML private Button rpmUpButton;
    @FXML private Button rpmDownButton;

    // Sekcja Sprzęgło
    @FXML private TextField clutchNameTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button clutchPressButton;
    @FXML private Button clutchReleaseButton;

    // Mapa i auto
    @FXML private Pane mapPane;
    @FXML private Label autoLabel;
    @FXML private ImageView carImageView;

    @FXML
    private void onStartButton() {
        samochod.wlacz();
        System.out.println("Kliknięto: Włącz");
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
        System.out.println("Kliknięto: Wyłącz");
    }

    @FXML
    private void onGearUpButton() {
        try {
            skrzynia.zwiekszBieg();
            System.out.println("Kliknięto: Zwiększ bieg : " + skrzynia.getAktBieg());
        } catch (Exception e) {
            System.out.println("Błąd zmiany biegu: " + e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() {
        try {
            skrzynia.zmniejszBieg();
            System.out.println("Kliknięto: Zmniejsz bieg : " + skrzynia.getAktBieg());
        } catch (Exception e) {
            System.out.println("Błąd zmiany biegu: " + e.getMessage());
        }
    }

    @FXML
    private void onRpmUpButton() {
        silnik.zwiekszObroty();
        System.out.println("Kliknięto: Dodaj gazu : " + silnik.getObroty());
    }

    @FXML
    private void onRpmDownButton() {
        silnik.zmniejszObroty();
        System.out.println("Kliknięto: Ujmij gazu : " + silnik.getObroty());
    }

    @FXML
    private void onClutchPressButton() {
        sprzeglo.wcisnij();
        System.out.println("Kliknięto: Naciśnij sprzęgło");
    }

    @FXML
    private void onClutchReleaseButton() {
        sprzeglo.zwolnij();
        System.out.println("Kliknięto: Zwolnij sprzęgło");
    }

    private void refresh(){
        modelTextField.setText(samochod.getModel());
        speedTextField.setText(String.valueOf(samochod.getAktPredkosc()));
        plateTextField.setText(String.valueOf(samochod.getNrRejest()));

    }


}