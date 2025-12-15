package com.ucb.enviosya.model.auth;

import com.ucb.enviosya.model.repositorios.UsuariosRepositorio;
import com.ucb.enviosya.model.usuarios.Usuario;

public class UsuarioLoginServicio implements UsuarioLogin {
    private UsuariosRepositorio usuariosRepositorio;

    public UsuarioLoginServicio() {
        this.usuariosRepositorio = new UsuariosRepositorio();
    }

    @Override
    public Usuario login(String correo, String password) {
        Usuario usuarioEncontrado = usuariosRepositorio.findByCorreo(correo);
        if(usuarioEncontrado != null && usuarioEncontrado.getPassword().equals(password)){
            return usuarioEncontrado;
        }
        return null;


    }
}
