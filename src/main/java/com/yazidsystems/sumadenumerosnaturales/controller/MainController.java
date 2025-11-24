package com.yazidsystems.sumadenumerosnaturales.controller;

import com.yazidsystems.sumadenumerosnaturales.funciones.SumaNumerosNaturales;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Label lblResultado;

    @FXML
    private TextField txtNumero;

    @FXML
    void OnSumar(ActionEvent event) {
        SumaNumerosNaturales sumaRecursiva= new SumaNumerosNaturales();
        sumaRecursiva.SumaRecursiva(Integer.parseInt(txtNumero.getText()));
        lblResultado.setText(String.valueOf(sumaRecursiva.SumaRecursiva(Integer.parseInt(txtNumero.getText()))));


    }

}
