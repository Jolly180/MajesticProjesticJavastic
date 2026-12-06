package it.unife;

import java.io.IOException;

import javafx.fxml.FXML;
@SuppressWarnings("unused")

public class CreaClienteController {

    @FXML
    private void creaCliente() throws IOException {
        String nome = "";
        String cognome = "";
        Indirizzo indirizzo = new Indirizzo(0, "a", 0, "Ferrara", "FE");
        String telefono = "";
        String email = "";
        Cliente c = new Cliente(nome, cognome, indirizzo, telefono, email);
        App.aggiungiCliente(c);
    }
}