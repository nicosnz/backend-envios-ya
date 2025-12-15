package com.ucb.enviosya.model.paquete;

public class PaqueteMediano extends Paquete{
    protected PaqueteMediano(double peso, String descripcion) {
        super(peso,12,descripcion);
    }

    @Override
    public double calcularCosto() {
        return peso * tarifaFija;
    }
}
