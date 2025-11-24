module com.yazidsystems.sumadenumerosnaturales {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.yazidsystems.sumadenumerosnaturales to javafx.fxml;
    exports com.yazidsystems.sumadenumerosnaturales;
    exports com.yazidsystems.sumadenumerosnaturales.controller;
    opens com.yazidsystems.sumadenumerosnaturales.controller to javafx.fxml;
}