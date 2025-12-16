
package com.ucb.enviosya.model.envio;

import com.ucb.enviosya.model.usuarios.Operador;
import com.ucb.enviosya.model.usuarios.Repartidor;

public class EnvioEntregado implements EstadoEnvio{
    private String nombreEstado;

    public EnvioEntregado(){
        nombreEstado = "Envio entregado";
    }


    @Override
    public void asignarEnvioRepartidor(Envio envio, Repartidor repartidor) {
        System.out.println("Estado: " + this.nombreEstado + "no se puede realizar la accion");
    }

    @Override
    public void asignarEnvioEnTransito(Envio envio) {
        System.out.println("Estado: " + this.nombreEstado + "no se puede realizar la accion");
    }

    @Override
    public void asignarEnvioEntregado(Envio envio) {
        System.out.println("Envio entregado con exito");
    }
    @Override
    public String getNombreEstado() {
        return nombreEstado;
    }
}
