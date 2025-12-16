package com.ucb.enviosya.model.usuarios;

import java.util.List;

public class ObtenerEnviosRepartidores implements ObtenerEnvios {
    public List<Repartidor> obtenerEnvios(){
        List<Repartidor> repartidoresConEnvios = Operador.getInstance().getRepartidores().stream()
                .filter(r -> r.getEnviosAsignados() != null && !r.getEnviosAsignados().isEmpty())
                .toList();
        return  repartidoresConEnvios;
    }
}
