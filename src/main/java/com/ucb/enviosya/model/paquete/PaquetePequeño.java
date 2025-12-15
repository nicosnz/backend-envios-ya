package com.ucb.enviosya.model.paquete;

public class PaquetePequeño extends Paquete {
    protected PaquetePequeño(double peso,String descripcion) {
        super(peso, 8, descripcion);
    }

    @Override
    public double calcularCosto() {
        return  peso * tarifaFija;

    }
}
