package com.ucb.enviosya.model.envio;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.ucb.enviosya.model.paquete.Paquete;
import com.ucb.enviosya.model.usuarios.Cliente;
import com.ucb.enviosya.model.usuarios.Repartidor;

import java.time.LocalDate;
import java.util.UUID;

public class Envio {
    private String id;
    private String ciudadOrigen;
    private String ciudadDestino;
    private Cliente clienteOrigen;
    private Cliente clienteDestino;
    private EstadoEnvio estadoEnvio;
    private double precioTotal;
    private LocalDate fechaEnvio;
    private Paquete tipoPaquete;
    @JsonBackReference
    private Repartidor repartidor;

    public Envio( String origenEnvio, String destinoEnvio, double precioTotal,
                 Paquete tipoPaquete,Cliente clienteOrigen, Cliente clienteDestino) {
        this.id = UUID.randomUUID().toString();
        this.ciudadOrigen = origenEnvio;
        this.ciudadDestino = destinoEnvio;
        this.estadoEnvio = new EnvioCreado();
        this.precioTotal = precioTotal;
        this.fechaEnvio = LocalDate.now();
        this.tipoPaquete = tipoPaquete;
        this.repartidor = null;
        this.clienteOrigen = clienteOrigen;
        this.clienteDestino = clienteDestino;
    }

    public void asignarEnvioRepartidor(Repartidor repartidor){
        this.estadoEnvio.asignarEnvioRepartidor(this,repartidor);
    }
    public void asignarEnvioEnTransito(){
        this.estadoEnvio.asignarEnvioEnTransito(this);
    }
    public void asignarEnvioEntregado(){
        this.estadoEnvio.asignarEnvioEntregado(this);
    }

    public String getId() {
        return id;
    }

    public String getOrigenEnvio() {
        return ciudadOrigen;
    }

    public String getCiudadDestino() {
        return ciudadDestino;
    }


    public EstadoEnvio getEstadoEnvio() {
        return estadoEnvio;
    }

    public void setEstadoEnvio(EstadoEnvio estadoEnvio) {
        this.estadoEnvio = estadoEnvio;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    public LocalDate getFechaEnvio() {
        return fechaEnvio;
    }


    public Paquete getTipoPaquete() {
        return tipoPaquete;
    }

    public void setTipoPaquete(Paquete tipoPaquete) {
        this.tipoPaquete = tipoPaquete;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }

    public void setRepartidor(Repartidor repartidor) {
        this.repartidor = repartidor;
    }

    public Cliente getClienteOrigen() {
        return clienteOrigen;
    }

    public void setClienteOrigen(Cliente clienteOrigen) {
        this.clienteOrigen = clienteOrigen;
    }

    public Cliente getClienteDestino() {
        return clienteDestino;
    }

    public void setClienteDestino(Cliente clienteDestino) {
        this.clienteDestino = clienteDestino;
    }
}
