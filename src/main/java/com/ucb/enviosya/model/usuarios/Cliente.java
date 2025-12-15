package com.ucb.enviosya.model.usuarios;



public class Cliente extends Usuario{

    private int telefono;


    public Cliente(String nombre, String correo, String password,int telefono) {
        super(nombre, correo, password, "Cliente");
        this.telefono = telefono;

    }



    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }
}
