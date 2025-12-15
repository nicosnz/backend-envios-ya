package com.ucb.enviosya.model.paquete;

public class PaqueteGrande extends Paquete{
    protected PaqueteGrande(double peso, String descripcion) {
        super(peso, 20,descripcion);
    }

    @Override
    public double calcularCosto() {
        return peso * tarifaFija;
    }
}
