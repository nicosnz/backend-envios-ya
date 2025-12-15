package com.ucb.enviosya.model.cotizacion;

import com.ucb.enviosya.model.envio.Envio;
import com.ucb.enviosya.model.paquete.Paquete;

import java.util.Map;

public class CotizacionLocal implements EstrategiaCotizacion{
    private Map<String,Integer> ciudades;

    public CotizacionLocal(){
        ciudades = Map.of("La Paz",10,"Pando",9,"Beni",8,"Santa Cruz de la Sierra",7,"Chuquisaca",6,"Cochabamba",6,"Oruro",5,"Potosi",4,"Tarija",3);
    }

    @Override
    public double cotizar(String ciudadDestino, Paquete tipoPaquete) {
        double precioPaquete = tipoPaquete.calcularCosto();
        int precioViaje = ciudades.get(ciudadDestino);
        return precioPaquete + precioViaje;
    }
    public Integer getPrecioCiudad(String ciudad){
        return ciudades.get(ciudad);
    }
}
