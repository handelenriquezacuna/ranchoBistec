package com.rancho.modelo;

//  ENUMs para la entidad Evento
public enum TipoEvento {
    // Tipos de Evento
    VACUNACION("Vacunación"),
    DESPARASITACION("Desparasitación"),
    PESAJE("Pesaje"),
    TRASLADO_LOTE("Traslado de Lote"),
    CUARENTENA("Cuarentena");

    // Atributos
    private final String descripcion;
    // Constructor
    TipoEvento(String descripcion) {
        this.descripcion = descripcion;
    }

    // Getters
    public String getDescripcion() {
        return descripcion;
    }

    // ToString
    @Override
    public String toString() {
        return descripcion;
    }
}