package com.ucb.enviosya.model.usuarios;
import java.util.List;
import java.util.stream.Collectors;

public class ObtenerEnviosTransito {
    public static List<Repartidor> obtenerEnviosTransito() {
        return Operador.getInstance().getRepartidores().stream()
                .filter(r -> r.getEnviosAsignados() != null && !r.getEnviosAsignados().isEmpty())
                .filter(r -> r.getEnviosAsignados().stream()
                        .anyMatch(envio -> "Envio en tránsito"
                                .equals(envio.getEstadoEnvio().getNombreEstado())))
                .collect(Collectors.toList());
    }
}



