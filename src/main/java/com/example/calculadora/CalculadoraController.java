package com.example.calculadora;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class CalculadoraController {
    @FXML
    private Label lblOperacion;
    @FXML
    private Label lblResultado;

    private double resultado;

    private String operando1 ="";
    private String operando2 ="";
    private String operador ="";


    @FXML
    private void pulsarNumero(ActionEvent numeroPulsado) {

        Button pulsado = (Button) numeroPulsado.getSource();
        operando1 += pulsado.getText();
        lblResultado.setText(operando1);

    }

    @FXML
    private void pulsarOperador(ActionEvent operadorPulsado) {

        operando2 = operando1;
        operando1 = "";
        operador = ((Button) operadorPulsado.getSource()).getText();
        lblOperacion.setText(String.format("%s %s", operando2, operador));

    }
    @FXML
    private void pulsarReset(ActionEvent resetPulsado) {
        lblResultado.setText("0");
        lblOperacion.setText("");
        operando1 = "";
        operando2 = "";
        operador ="";
    }
    @FXML
    private void pulsarIgual(ActionEvent igualPulsado) {

        double primero = 0;
        try {
            primero = Double.parseDouble(operando2);
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }
        double segundo = 0;
        try {
            segundo = Double.parseDouble(operando1);
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }

        switch (operador) {
            case "+" -> resultado = primero + segundo;
            case "-" -> resultado = primero - segundo;
            case "x" -> resultado = primero * segundo;
            case "/" -> {
                if (segundo != 0){resultado = primero / segundo;} else {lblResultado.setText("no se puede dividir entre cero");}
            }
            default  -> resultado = 0;
        };

    }
}
