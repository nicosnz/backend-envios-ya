package com.ucb.enviosya.model.usuarios;
import com.ucb.enviosya.model.envio.Envio;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.List;
public class EnviosPorDepartamento {

    public static Map<String, Long> obtenerCantidadPorDepartamento() {
        List<Envio> envios = Operador.getInstance().getEnviosAsignados();

        return envios.stream()
                .collect(Collectors.groupingBy(
                        Envio::getOrigenEnvio,
                        Collectors.counting()
                ));
    }


}
