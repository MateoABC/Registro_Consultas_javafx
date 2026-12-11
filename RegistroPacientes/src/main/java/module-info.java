module com.registro {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.registro to javafx.fxml;
    exports com.registro;
    exports com.registro.controller;
    opens com.registro.controller to javafx.fxml;
}