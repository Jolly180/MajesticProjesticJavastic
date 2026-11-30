package it.unife;

import java.io.IOException;
import javafx.fxml.FXML;

public class ProdottiController {

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}