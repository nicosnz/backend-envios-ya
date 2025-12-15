package com.ucb.enviosya.model.usuarios;

import com.ucb.enviosya.model.envio.Envio;

import java.util.ArrayList;
import java.util.List;

public class Operador extends Usuario {

    private List<Envio> enviosNoAsignados;
    private List<Envio> enviosAsignados;
    private List<Envio> enviosCompletados;
    private List<Repartidor> repartidores;


    private static final Operador instancia = new Operador();


    private Operador() {
        super("Nicolas Oly","nicolas@gmail.com","12345678","Operador");
        this.enviosNoAsignados = new ArrayList<>();
        this.enviosAsignados = new ArrayList<>();
        this.enviosCompletados = new ArrayList<>();
        this.repartidores = new ArrayList<>();
        repartidores.add(new Repartidor("Franco","franco@gmail.com", "12345678"));
        repartidores.add(new Repartidor("Eduardo","eduardo@gmail.com", "12345678"));

    }


    public static Operador getInstance() {
        return instancia;
    }

    public List<Envio> getEnviosNoAsignados() {
        return enviosNoAsignados;
    }

    public void setEnviosNoAsignados(List<Envio> enviosNoAsignados) {
        this.enviosNoAsignados = enviosNoAsignados;
    }

    public List<Envio> getEnviosAsignados() {
        return enviosAsignados;
    }

    public List<Envio> getEnviosCompletados() {
        return enviosCompletados;
    }

    public void setEnviosCompletados(List<Envio> enviosCompletados) {
        this.enviosCompletados = enviosCompletados;
    }



    public void setEnviosAsignados(List<Envio> enviosAsignados) {
        this.enviosAsignados = enviosAsignados;
    }

    public List<Repartidor> getRepartidores() {
        return repartidores;
    }

    public void setRepartidores(List<Repartidor> repartidores) {
        this.repartidores = repartidores;
    }
}

