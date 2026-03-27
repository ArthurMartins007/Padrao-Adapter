package com.example.controller;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class PainelAntigoController {

    public void mostrarLinha(String horario, String destino, String status, VBox container) {
        HBox linhaVisual = new HBox();
        linhaVisual.setSpacing(15);
        linhaVisual.setPadding(new Insets(8, 0, 8, 0));
        Label lblHorario = criarPlaquinha(horario, 100, "#FFCC00");
        Label lblDestino = criarPlaquinha(destino, 200, "#FFCC00");
        String corDoStatus = "#FFCC00";
        if (status.equals("CANCELADO")) {
            corDoStatus = "#FF3333";
        } else if (status.equals("EMBARCADO")) {
            corDoStatus = "#33FF33";
        }

        Label lblStatus = criarPlaquinha(status, 150, corDoStatus);
        linhaVisual.getChildren().addAll(lblHorario, lblDestino, lblStatus);
        container.getChildren().add(linhaVisual);
    }

    private Label criarPlaquinha(String texto, double largura, String corHexadecimal) {
        Label label = new Label(texto);
        label.setPrefWidth(largura);
        label.setTextFill(Color.web(corHexadecimal));
        label.setFont(Font.font("Courier New", FontWeight.BOLD, 20)); // Aumentei um pouco a fonte

        // CSS
        String estiloCSS =
                "-fx-background-color: #0a0a0a; " +
                        "-fx-padding: 4 8 4 8; " +
                        "-fx-border-color: #333333; " +
                        "-fx-border-width: 2; " +
                        "-fx-border-radius: 4; " +
                        "-fx-background-radius: 4; " +
                        "-fx-effect: dropshadow(gaussian, " + corHexadecimal + "44, 10, 0.0, 0, 0);";

        label.setStyle(estiloCSS);

        return label;
    }
}