package com.ucb.enviosya.model.usuarios;

import java.util.List;

public class ObtenerEnviosRepartidores {
    public static List<Repartidor> enviosRepartidores(){
        List<Repartidor> repartidoresConEnvios = Operador.getInstance().getRepartidores().stream()
                .filter(r -> r.getEnviosAsignados() != null && !r.getEnviosAsignados().isEmpty())
                .toList();
        return  repartidoresConEnvios;
    }
}
