package cl.duoc.estacionamientocentral.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class EstacionamientoController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
