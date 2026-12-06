package it.unife;

import java.io.IOException;

import javafx.fxml.FXML;
@SuppressWarnings("unused")

public class ClientiController {

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }

    @FXML
    private void switchToCreaCliente() throws IOException {
        App.setRoot("creaCliente");
    }

}