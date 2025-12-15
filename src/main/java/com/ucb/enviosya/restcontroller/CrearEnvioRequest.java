package com.ucb.enviosya.restcontroller;

import com.ucb.enviosya.model.paquete.Paquete;
import com.ucb.enviosya.model.usuarios.Cliente;

public class CrearEnvioRequest {
    public String ciudadOrigen;
    public String ciudadDestino;
    public Cliente clienteOrigen;
    public Cliente clienteDestino;
    public Paquete tipoPaquete;


}
