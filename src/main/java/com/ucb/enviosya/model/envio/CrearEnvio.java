package com.ucb.enviosya.model.envio;

import com.ucb.enviosya.model.cotizacion.EstrategiaCotizacion;
import com.ucb.enviosya.model.paquete.Paquete;
import com.ucb.enviosya.model.usuarios.Cliente;
import com.ucb.enviosya.model.usuarios.Operador;


public class CrearEnvio {

    public static Envio crearEnvio(EstrategiaCotizacion estrategiaCotizacion, String ciudadOrigen, String ciudadDestino,
                                   Paquete tipoPaquete, Cliente clienteOrigen, Cliente clienteDestino, Operador operador){
        double precioTotal = estrategiaCotizacion.cotizar(ciudadDestino,tipoPaquete);
        Envio envio = new Envio(ciudadOrigen,ciudadDestino,precioTotal,tipoPaquete,clienteOrigen,clienteDestino);
        AsignarEnvioOperador.asignarEnvioOperador(envio,operador);
        return envio;

    }
}
