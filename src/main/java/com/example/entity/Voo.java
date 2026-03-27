package com.example.entity;

import java.time.LocalDateTime;

public class Voo {
    private static int contadorID = 0;
    private int id;
    private String destino;
    private Status status;
    private LocalDateTime horario;


    public Voo(String destino ) {
        this.contadorID ++;
        this.id = contadorID;
        this.destino = destino;
        this.status = Status.DISPONIVEL;
        this.horario = LocalDateTime.now();
    }


    public int getId() {
        return id;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        // formatador para deixar a data melhor
        java.time.format.DateTimeFormatter formatador = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String horarioFormatado = this.horario.format(formatador);

        return "Voo Digital [ID: " + id +
                " | Destino: " + destino +
                " | Status: " + status +
                " | Horário: " + horarioFormatado + "]";
    }


}
