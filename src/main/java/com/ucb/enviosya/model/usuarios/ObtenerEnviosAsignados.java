package com.ucb.enviosya.model.usuarios;



import java.util.List;


import java.util.stream.Collectors;

public class ObtenerEnviosAsignados {

    public static List<Repartidor> obtenerEnviosAsignados() {
        return Operador.getInstance().getRepartidores().stream()
                .filter(r -> r.getEnviosAsignados() != null && !r.getEnviosAsignados().isEmpty())
                .filter(r -> r.getEnviosAsignados().stream()
                        .anyMatch(envio -> "Envio Asignado a un Repartidor"
                                .equals(envio.getEstadoEnvio().getNombreEstado())))
                .collect(Collectors.toList());
    }
}
