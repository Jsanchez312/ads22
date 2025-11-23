module com.example.ads {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.ads to javafx.fxml;
    exports com.example.ads;
    exports ui;
    exports model;
    exports controller;
}