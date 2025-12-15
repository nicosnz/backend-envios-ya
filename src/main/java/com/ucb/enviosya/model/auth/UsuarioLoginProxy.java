package com.ucb.enviosya.model.auth;

import com.ucb.enviosya.model.usuarios.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioLoginProxy implements UsuarioLogin{
    private UsuarioLoginServicio servicioReal;
    private int intentosFallidos = 0;

    public UsuarioLoginProxy() {
        this.servicioReal = new UsuarioLoginServicio();
    }

    @Override
    public Usuario login(String correo, String password) {
        if (intentosFallidos >= 3) {
            System.out.println("Cuenta bloqueada por demasiados intentos.");
            return null;
        }

        Usuario resultado = servicioReal.login(correo, password);

        if (resultado == null) {
            intentosFallidos++;
            System.out.println("Intento fallido #" + intentosFallidos);
        } else {
            intentosFallidos = 0;
            System.out.println("Login exitoso!");
        }

        return resultado;
    }
}
