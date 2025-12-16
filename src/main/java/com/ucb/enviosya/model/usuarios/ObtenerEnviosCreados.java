package com.ucb.enviosya.model.usuarios;

import com.ucb.enviosya.model.envio.Envio;

import java.util.List;
import java.util.stream.Collectors;

public class ObtenerEnviosCreados {
    public static  List<Envio> obtenerEnviosCreados() {
        List<Envio> envios = Operador.getInstance().getEnviosAsignados();
        return envios.stream()
                .filter(envio -> "Envio Creado".equals(envio.getEstadoEnvio().getNombreEstado()))
                .collect(Collectors.toList());
    }

}
