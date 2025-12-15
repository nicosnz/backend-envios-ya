package com.ucb.enviosya.restcontroller;

import com.ucb.enviosya.model.auth.UsuarioLoginProxy;
import com.ucb.enviosya.model.cotizacion.CotizacionLocal;
import com.ucb.enviosya.model.envio.CrearEnvio;
import com.ucb.enviosya.model.envio.Envio;

import com.ucb.enviosya.model.paquete.Paquete;
import com.ucb.enviosya.model.repositorios.UsuariosRepositorio;
import com.ucb.enviosya.model.usuarios.Operador;
import com.ucb.enviosya.model.usuarios.Repartidor;
import com.ucb.enviosya.model.usuarios.Usuario;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class MainController {
    private final UsuarioLoginProxy usuarioLoginProxy;
    private final UsuariosRepositorio usuariosRepositorio;
    public MainController(UsuarioLoginProxy usuarioLoginProxy,UsuariosRepositorio usuariosRepositorio){
        this.usuarioLoginProxy = usuarioLoginProxy;
        this.usuariosRepositorio = usuariosRepositorio;
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Usuario usuario = usuarioLoginProxy.login(request.getCorreo(), request.getPassword());

        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Credenciales inválidas");
        }


        return ResponseEntity.ok(usuario);
    }
    @PostMapping
    public ResponseEntity<Envio> crearEnvio(@RequestBody CrearEnvioRequest nuevoEnvio){
        Operador operador = Operador.getInstance();
        Envio nuevo = CrearEnvio.crearEnvio(new CotizacionLocal(),nuevoEnvio.ciudadOrigen,nuevoEnvio.ciudadDestino,
                nuevoEnvio.tipoPaquete,nuevoEnvio.clienteOrigen,nuevoEnvio.clienteDestino,operador);
        return ResponseEntity.ok(nuevo);
    }
    @GetMapping("/operador/mis-envios-asignados")
    public ResponseEntity<List<Envio>> obtenerEnviosAsignadosOperador(){
        List<Envio> envios = Operador.getInstance().getEnviosAsignados();
        if (envios.isEmpty()) {

            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(envios);
    }
    @GetMapping("/operador/mis-envios-no-asignados")
    public ResponseEntity<List<Envio>> obtenerEnviosNoAsignadosOperador(){
        List<Envio> envios = Operador.getInstance().getEnviosNoAsignados();
        if (envios.isEmpty()) {

            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(envios);
    }
    @GetMapping("/operador/mis-envios-completados")
    public ResponseEntity<List<Envio>> obtenerEnviosCompletadosOperador(){
        List<Envio> envios = Operador.getInstance().getEnviosCompletados();
        if (envios.isEmpty()) {

            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(envios);
    }
    @GetMapping("/operador/envios-repartidores")
    public ResponseEntity<List<Repartidor>> obtenerEnviosRepartidores(){
        List<Repartidor> repartidoresConEnvios = Operador.getInstance().getRepartidores().stream()
                .filter(r -> r.getEnviosAsignados() != null && !r.getEnviosAsignados().isEmpty())
                .toList();


        if (repartidoresConEnvios.isEmpty()) {

            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(repartidoresConEnvios);
    }
    @GetMapping("/operador/mis-repartidores")
    public ResponseEntity<List<Repartidor>> obtenerRepartidores(){
        List<Repartidor> repartidores = Operador.getInstance().getRepartidores();
        if (repartidores.isEmpty()) {

            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(repartidores);
    }
    @GetMapping("/repartidor/mis-envios-asignados/{correo}")
    public ResponseEntity<List<Envio>> obtenerEnviosRepartidor(@PathVariable String correo) {
        List<Envio> envios = Operador.getInstance().getEnviosAsignados();
        List<Envio> enviosDelRepartidor = envios.stream()
                .filter(envio -> envio.getRepartidor() != null &&
                        envio.getRepartidor().getCorreo().equals(correo))
                .toList();

        if (enviosDelRepartidor.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(enviosDelRepartidor);
    }
    @PostMapping("/obtener-usuario")
    public ResponseEntity<Usuario> obtenerUsuario(@RequestParam String correo) {
        Usuario usuario = this.usuariosRepositorio.findByCorreo(correo);

        return ResponseEntity.ok(usuario);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Envio> asignarRepartidor(
            @PathVariable String id,
            @RequestBody Repartidor repartidor
            ){
        List<Envio> envios = Operador.getInstance().getEnviosNoAsignados();
        Envio envio = envios.stream().filter(envio1 -> envio1.getId().equals(id)).findFirst().orElse(null);
        Repartidor repartidor1 = Operador.getInstance().getRepartidores().stream().filter(repart -> repart.getId()
                .equals(repartidor.getId())).findFirst().orElse(null);
        envio.asignarEnvioRepartidor(repartidor1);
        Operador.getInstance().getEnviosNoAsignados().remove(envio);
        Operador.getInstance().getEnviosAsignados().add(envio);
        return ResponseEntity.ok(envio);
    }
    @PatchMapping("marcar-envio-en-transito/{id}")
    public ResponseEntity<Envio> marcarEnvioEnTransito(
            @PathVariable String id
            ){
        List<Envio> envios = Operador.getInstance().getEnviosAsignados();
        Envio envio = envios.stream().filter(envio1 -> envio1.getId().equals(id)).findFirst().orElse(null);
        envio.asignarEnvioEnTransito();
        return ResponseEntity.ok(envio);
    }
    @PatchMapping("marcar-envio-completado/{id}")
    public ResponseEntity<Envio> marcarEnvioCompletado(
            @PathVariable String id
            ){
        List<Envio> envios = Operador.getInstance().getEnviosAsignados();
        Envio envio = envios.stream().filter(envio1 -> envio1.getId().equals(id)).findFirst().orElse(null);
        envio.asignarEnvioEntregado();
        return ResponseEntity.ok(envio);
    }

    @GetMapping("/cotizar/distancia")
    public ResponseEntity<Integer> cotizarPorDistancia(@RequestParam String ciudadDestino) {
        CotizacionLocal cotizacionLocal = new CotizacionLocal();
        Integer precio = cotizacionLocal.getPrecioCiudad(ciudadDestino);
        return ResponseEntity.ok(precio);
    }

    @PostMapping("/cotizar/paquete")
    public ResponseEntity<Double> cotizarPorDistancia(@RequestBody Paquete tipoPaquete){

        double precio = tipoPaquete.calcularCosto();
        return ResponseEntity.ok(precio);
    }
}
