package com.ucb.enviosya.model.cotizacion;

import com.ucb.enviosya.model.envio.Envio;
import com.ucb.enviosya.model.paquete.Paquete;

public interface EstrategiaCotizacion {
    double cotizar(String ciudadDestino, Paquete tipoPaquete);
}
