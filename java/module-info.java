module org.example.examenmap {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.almasb.fxgl.all;


    // This allows JavaFX to instantiate your Main class and Controllers
    exports view.gui;
    opens view.gui to javafx.fxml, javafx.graphics;

    // Keep existing configurations for other packages if necessary
    opens org.example.examenmap to javafx.fxml;
    exports org.example.examenmap;
}