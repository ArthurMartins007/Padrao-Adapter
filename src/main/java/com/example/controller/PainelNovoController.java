package com.example.controller;

import com.example.adapter.AdaptadorPainelAntigo;
import com.example.adapter.PainelModerno; // Importe a interface
import com.example.entity.GeradorDeVoo;
import com.example.entity.Voo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import java.util.List;

public class PainelNovoController {

    @FXML
    private ListView<Voo> listaVoosModernos;

    @FXML
    private VBox containerDasLinhas;

    // O clienteenxerga só o interface moderna
    private PainelModerno adaptador;

    @FXML
    public void initialize() {
        this.adaptador = new AdaptadorPainelAntigo();
    }

    @FXML
    public void atualizar(ActionEvent event) {
        List<Voo> voos = GeradorDeVoo.criarVoo();
        listaVoosModernos.getItems().setAll(voos);

        adaptador.atualizarPainel(voos, containerDasLinhas);
    }
}