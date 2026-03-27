package com.example.adapter;

import com.example.controller.PainelAntigoController;
import com.example.entity.Voo;
import javafx.scene.layout.VBox;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AdaptadorPainelAntigo extends PainelAntigoController implements PainelModerno {

    @Override
    public void atualizarPainel(List<Voo> voos, VBox containerDasLinhas) {
        containerDasLinhas.getChildren().clear();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("HH:mm");

        for (Voo voo : voos) {
            String horarioTexto = voo.getHorario().format(formatador);
            String destinoTexto = voo.getDestino().toUpperCase();
            String statusTexto = voo.getStatus().name();

            this.mostrarLinha(horarioTexto, destinoTexto, statusTexto, containerDasLinhas);
        }
    }
}