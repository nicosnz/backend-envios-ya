package com.ucb.enviosya.model.usuarios;
import java.util.List;
import java.util.stream.Collectors;
public class ObtenerEnviosEntregados {
    public static List<Repartidor> obtenerEnviosEntregados() {
        return Operador.getInstance().getRepartidores().stream()
                .filter(r -> r.getEnviosAsignados() != null && !r.getEnviosAsignados().isEmpty())
                .filter(r -> r.getEnviosAsignados().stream()
                        .anyMatch(envio -> "Envio entregado"
                                .equals(envio.getEstadoEnvio().getNombreEstado())))
                .collect(Collectors.toList());
    }
}


