package com.ucb.enviosya.model.usuarios;

import java.util.ArrayList;
import java.util.List;

public class Administrador extends Usuario {
    private static final Administrador instancia = new Administrador();
    private List<Operador> operadores;

    public Administrador() {
        super("Camila Catorceno","camila@gmail.com","12345678","Admin");
        operadores = new ArrayList<>();
        operadores.add(Operador.getInstance());
    }

    public static Administrador getInstance() {
        return instancia;
    }

    public List<Operador> getOperadores() {
        return operadores;
    }

    public void setOperadores(List<Operador> operadores) {
        this.operadores = operadores;
    }
}
