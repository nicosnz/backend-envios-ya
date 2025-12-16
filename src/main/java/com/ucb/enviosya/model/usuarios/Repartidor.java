package com.ucb.enviosya.model.usuarios;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.ucb.enviosya.model.envio.Envio;

import java.util.ArrayList;
import java.util.List;


public class Repartidor extends Usuario {

    @JsonManagedReference
    private List<Envio> enviosAsignados;
    private boolean estaDisponible;

    public Repartidor(String nombre, String correo, String password) {
        super(nombre, correo, password, "Repartidor");
        this.enviosAsignados = new ArrayList<>();
        this.estaDisponible = true;
    }


    public List<Envio> getEnviosAsignados() {
        return enviosAsignados;
    }

    public void setEnviosAsignados(List<Envio> enviosAsignados) {
        this.enviosAsignados = enviosAsignados;
    }

    public boolean getEstaDisponible() {
        return estaDisponible;
    }

    public void setEstaDisponible(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
    }
}
