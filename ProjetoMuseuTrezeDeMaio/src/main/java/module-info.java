module com.example.projetomuseutrezedemaio {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires java.desktop;
    requires jbcrypt;
    opens com.example.projetomuseutrezedemaio.controller to javafx.fxml;
    opens com.example.projetomuseutrezedemaio to javafx.fxml;
    opens com.example.projetomuseutrezedemaio.model to javafx.base;
    exports com.example.projetomuseutrezedemaio;
}