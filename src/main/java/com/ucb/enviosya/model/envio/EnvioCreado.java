package com.ucb.enviosya.model.envio;


import com.ucb.enviosya.model.usuarios.Repartidor;

public class EnvioCreado implements EstadoEnvio{
    private String nombreEstado;
    public EnvioCreado(){
        nombreEstado = "Envio Creado";
    }

    @Override
    public void asignarEnvioRepartidor(Envio envio, Repartidor repartidor) {
        envio.setRepartidor(repartidor);
        repartidor.getEnviosAsignados().add(envio);
        repartidor.setEstaDisponible(false);
        envio.setEstadoEnvio(new EnvioAsignado());
    }

    @Override
    public void asignarEnvioEnTransito(Envio envio) {
        System.out.println("Estado: " + this.nombreEstado + "no se puede realizar la accion");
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
