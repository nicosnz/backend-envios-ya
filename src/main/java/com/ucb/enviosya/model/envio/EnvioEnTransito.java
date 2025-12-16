package com.ucb.enviosya.model.envio;

import com.ucb.enviosya.model.usuarios.Operador;
import com.ucb.enviosya.model.usuarios.Repartidor;

public class EnvioEnTransito implements EstadoEnvio{
    private String nombreEstado;
    public EnvioEnTransito(){
        nombreEstado = "Envio en tránsito";
    }


    @Override
    public void asignarEnvioRepartidor(Envio envio, Repartidor repartidor) {
        System.out.println("Estado: " + this.nombreEstado + "no se puede realizar la accion");
    }

    @Override
    public void asignarEnvioEnTransito(Envio envio) {
        System.out.println("El envio ya esta en transito");
    }

    @Override
    public void asignarEnvioEntregado(Envio envio) {
        envio.getRepartidor().setEstaDisponible(true);
        envio.setEstadoEnvio(new EnvioEntregado());
    }
    @Override
    public String getNombreEstado() {
        return nombreEstado;
    }
}
