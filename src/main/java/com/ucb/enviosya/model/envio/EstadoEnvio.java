package com.ucb.enviosya.model.envio;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.ucb.enviosya.model.usuarios.Operador;
import com.ucb.enviosya.model.usuarios.Repartidor;
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "tipo"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = EnvioCreado.class, name = "CREADO"),
        @JsonSubTypes.Type(value = EnvioAsignado.class, name = "ASIGNADO"),
        @JsonSubTypes.Type(value = EnvioEnTransito.class, name = "TRANSITO"),
        @JsonSubTypes.Type(value = EnvioEntregado.class, name = "ENTREGADO")})
public interface EstadoEnvio {
    void asignarEnvioRepartidor(Envio envio, Repartidor repartidor);
    void asignarEnvioEnTransito(Envio envio);
    void asignarEnvioEntregado(Envio envio);
    String getNombreEstado();
}
