package com.example.entity;

import java.util.ArrayList;
import java.util.List;

public class GeradorDeVoo {


    public static List<Voo> criarVoo() {
        List<Voo> criados = new ArrayList<>();

        Voo v1 = new Voo("Maldivas");
        criados.add(v1);
        Voo v2 = new Voo("Goiania");
        criados.add(v2);
        Voo v3 = new Voo("Paris");
        criados.add(v3);
        Voo v4 = new Voo("China");
        criados.add(v4);
        Voo v5 = new Voo("China");
        criados.add(v5);


        v5.setStatus(Status.EMBARCADO);
        v3.setStatus(Status.CANCELADO);
        return criados;
    }

}
