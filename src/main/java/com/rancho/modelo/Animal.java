package com.rancho.modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Clase para la entidad Animal
public class Animal implements Serializable {
    // Serial version UID
    private static final long serialVersionUID = 1L;
    // Atributos
    private int idAnimal;
    private String identificacion;
    private String raza;
    private String sexo;
    private LocalDate fechaNacimiento;
    private Double pesoNacimiento;
    private String nombre;
    private String colorPelaje;
    private String notas;
    private boolean esComprado;
    private LocalDate fechaCompra;
    private String hatoOrigen;
    private String fotografia;
    private List<Evento> eventos;

    // Constructor para inicializar la lista
    public Animal() {
        this.eventos = new ArrayList<>();
    }

    // Constructor
    public Animal(String identificacion, String raza, String sexo, LocalDate fechaNacimiento, 
                  boolean esComprado) {
        this();
        this.identificacion = identificacion;
        this.raza = raza;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.esComprado = esComprado;
    }
    // Getters y Setters
    public int getIdAnimal() {
        return idAnimal;
    }

    public void setIdAnimal(int idAnimal) {
        this.idAnimal = idAnimal;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Double getPesoNacimiento() {
        return pesoNacimiento;
    }

    public void setPesoNacimiento(Double pesoNacimiento) {
        this.pesoNacimiento = pesoNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColorPelaje() {
        return colorPelaje;
    }

    public void setColorPelaje(String colorPelaje) {
        this.colorPelaje = colorPelaje;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public boolean isEsComprado() {
        return esComprado;
    }

    public void setEsComprado(boolean esComprado) {
        this.esComprado = esComprado;
    }

    public LocalDate getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(LocalDate fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public String getHatoOrigen() {
        return hatoOrigen;
    }

    public void setHatoOrigen(String hatoOrigen) {
        this.hatoOrigen = hatoOrigen;
    }

    public String getFotografia() {
        return fotografia;
    }

    public void setFotografia(String fotografia) {
        this.fotografia = fotografia;
    }

    public List<Evento> getEventos() {
        return eventos;
    }

    public void setEventos(List<Evento> eventos) {
        this.eventos = eventos;
    }

    public void agregarEvento(Evento evento) {
        this.eventos.add(evento);
    }

    @Override
    public String toString() {
        return "Animal{" +
                "idAnimal=" + idAnimal +
                ", identificacion='" + identificacion + '\'' +
                ", raza='" + raza + '\'' +
                ", nombre='" + nombre + '\'' +
                ", esComprado=" + esComprado +
                '}';
    }
}