package com.ucb.enviosya.model.envio;

import com.ucb.enviosya.model.usuarios.Operador;
import com.ucb.enviosya.model.usuarios.Repartidor;

public class EnvioAsignado implements EstadoEnvio{
    private String nombreEstado;
    public EnvioAsignado(){
        nombreEstado = "Envio Asignado a un Repartidor";
    }

    @Override
    public void asignarEnvioRepartidor(Envio envio, Repartidor repartidor) {
        System.out.println("El envio ya fue asignado a un repartidor");
    }

    @Override
    public void asignarEnvioEnTransito(Envio envio) {
        envio.setEstadoEnvio(new EnvioEnTransito());;
    }

    @Override
    public void asignarEnvioEntregado(Envio envio) {
        System.out.println("Estado: " + this.nombreEstado + "no se puede realizar la accion");
    }
    @Override
    public String getNombreEstado() {
        return nombreEstado;
    }
}
