package com.rancho.modelo;

import java.io.Serializable;
import java.time.LocalDate;

// Clase para la entidad Evento
public class Evento implements Serializable {
    // Serialización
    private static final long serialVersionUID = 1L;
    // Atributos
    private int idEvento;
    private int idAnimal;
    private TipoEvento tipoEvento;
    private LocalDate fechaEvento;
    private String estado;
    private String detalles;
    // Constructor vacio
    public Evento() {}

    // Constructor simplificado
    public Evento(int idAnimal, TipoEvento tipoEvento, LocalDate fechaEvento) {
        this.idAnimal = idAnimal;
        this.tipoEvento = tipoEvento;
        this.fechaEvento = fechaEvento;
    }

    // Constructor completo
    public Evento(int idAnimal, TipoEvento tipoEvento, LocalDate fechaEvento, 
                  String estado, String detalles) {
        this(idAnimal, tipoEvento, fechaEvento);
        this.estado = estado;
        this.detalles = detalles;
    }
    // Getters y Setters
    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public int getIdAnimal() {
        return idAnimal;
    }

    public void setIdAnimal(int idAnimal) {
        this.idAnimal = idAnimal;
    }

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(TipoEvento tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public LocalDate getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(LocalDate fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDetalles() {
        return detalles;
    }

    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }

    @Override
    public String toString() {
        return "Evento{" +
                "idEvento=" + idEvento +
                ", tipoEvento=" + tipoEvento +
                ", fechaEvento=" + fechaEvento +
                ", estado='" + estado + '\'' +
                ", detalles='" + detalles + '\'' +
                '}';
    }
}