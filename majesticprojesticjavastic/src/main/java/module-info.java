module it.unife {
    requires javafx.controls;
    requires javafx.fxml;

    opens it.unife to javafx.fxml;
    exports it.unife;
}
