package com.ucb.enviosya.model.auth;

import com.ucb.enviosya.model.usuarios.Usuario;

public interface UsuarioLogin {
    Usuario login(String correo, String password);
}
