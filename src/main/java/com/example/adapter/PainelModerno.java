package com.example.adapter;

import com.example.entity.Voo;
import javafx.scene.layout.VBox;
import java.util.List;

public interface PainelModerno {
    // É isso que o seu PainelNovoController espera poder fazer
    void atualizarPainel(List<Voo> voos, VBox containerDasLinhas);
}