module it.unife {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens it.unife to javafx.fxml;
    exports it.unife;
}
