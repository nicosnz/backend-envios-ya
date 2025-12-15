package com.ucb.enviosya.model.envio;

import com.ucb.enviosya.model.usuarios.Operador;

public class AsignarEnvioOperador {
    public static void asignarEnvioOperador(Envio envio, Operador operador){
        operador.getEnviosNoAsignados().add(envio);
    }
}
