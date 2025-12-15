package com.ucb.enviosya.model.repositorios;

import com.ucb.enviosya.model.usuarios.Cliente;
import com.ucb.enviosya.model.usuarios.Operador;
import com.ucb.enviosya.model.usuarios.Repartidor;
import com.ucb.enviosya.model.usuarios.Usuario;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class UsuariosRepositorio {
    private Map<String, Usuario> usuarios = new HashMap<>();

    public UsuariosRepositorio() {
        usuarios.put("matias@gmail.com", new Cliente("Matias","matias@gmail.com", "12345678",78448371));
        usuarios.put("emanuel@gmail.com", new Cliente("Emanuel","emanuel@gmail.com", "12345678",77195576));
        usuarios.put("eduardo@gmail.com", new Repartidor("Eduardo","eduardo@gmail.com", "12345678"));
        usuarios.put("franco@gmail.com", new Repartidor("Franco","franco@gmail.com", "12345678"));
        usuarios.put("nicolas@gmail.com", Operador.getInstance());
    }

    public Usuario findByCorreo(String correo) {
        return usuarios.get(correo);
    }
}
