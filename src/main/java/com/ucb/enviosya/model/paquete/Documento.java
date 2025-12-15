package com.ucb.enviosya.model.paquete;

public class Documento extends Paquete {
    public Documento(double peso, String descripcion) {
        super(peso, 5, descripcion);
    }

    @Override
    public double calcularCosto() {
        return peso * tarifaFija;
    }
}
