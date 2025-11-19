package org.example.sbopgave5temperaturkonverter;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private TextField txtCelsius;

    @FXML
    private Label lblResult;

    @FXML
    private Label lblError;

    @FXML
    private void onConvertClick() {
        lblError.setText("");
        lblResult.setText("");

        String input = txtCelsius.getText().trim();

        if (input.isEmpty()) {
            lblError.setText("Skriv en temperatur i Celsius");
            return;
        }

        try {
            double c = Double.parseDouble(input);
            double f = c * 1.8 + 32;
            lblResult.setText(String.format("%.2f °C = %.2f °F", c, f));
        } catch (NumberFormatException e) {
            lblError.setText("Det skal være et tal");
        }
    }
}