package it.unife;

import java.io.IOException;

import javafx.fxml.FXML;
@SuppressWarnings("unused")

public class PrimaryController {

    @FXML
    private void switchToClienti() throws IOException {
        App.setRoot("clienti");
    }

    @FXML
    private void switchToProdotti() throws IOException {
        App.setRoot("prodotti");
    }
}
