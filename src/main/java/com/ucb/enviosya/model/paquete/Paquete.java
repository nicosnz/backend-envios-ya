package com.ucb.enviosya.model.paquete;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonSubTypes;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "tipo"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Documento.class, name = "documento"),
        @JsonSubTypes.Type(value = PaquetePequeño.class, name = "pequeño"),
        @JsonSubTypes.Type(value = PaqueteMediano.class, name = "mediano"),
        @JsonSubTypes.Type(value = PaqueteGrande.class, name = "grande")
})
public abstract class Paquete {
    protected double peso;
    protected int tarifaFija;
    protected String descripcion;

    protected Paquete(double peso, int tarifaFija, String descripcion) {
        this.peso = peso;
        this.tarifaFija = tarifaFija;
        this.descripcion = descripcion;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getTarifaFija() {
        return tarifaFija;
    }

    public void setTarifaFija(int tarifaFija) {
        this.tarifaFija = tarifaFija;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public abstract double calcularCosto();
}
