package com.rancho.modelo;

import java.io.Serializable;

// Clase para la entidad Mensaje
public class Mensaje implements Serializable {
    // Constante para la serializacion
    private static final long serialVersionUID = 1L;

    // Enumeracion para las operaciones
    public enum TipoOperacion {
        REGISTRAR_ANIMAL,
        BUSCAR_ANIMAL_ID,
        BUSCAR_ANIMAL_IDENTIFICACION,
        LISTAR_ANIMALES,
        ACTUALIZAR_ANIMAL,
        ELIMINAR_ANIMAL,
        REGISTRAR_EVENTO,
        BUSCAR_EVENTOS_ANIMAL,
        LISTAR_EVENTOS,
        RESPUESTA_EXITOSA,
        RESPUESTA_ERROR
    }
    // Atributos
    private TipoOperacion operacion;
    private Object datos;
    private String mensaje;
    private boolean exitoso;
    // Constructor vacio
    public Mensaje() {}

    // Constructor simple
    public Mensaje(TipoOperacion operacion, Object datos) {
        this.operacion = operacion;
        this.datos = datos;
        this.exitoso = true;
    }

    // Constructor completo
    public Mensaje(TipoOperacion operacion, String mensaje, boolean exitoso) {
        this.operacion = operacion;
        this.mensaje = mensaje;
        this.exitoso = exitoso;
    }

    // Getters y setters
    public TipoOperacion getOperacion() {
        return operacion;
    }

    public void setOperacion(TipoOperacion operacion) {
        this.operacion = operacion;
    }

    public Object getDatos() {
        return datos;
    }

    public void setDatos(Object datos) {
        this.datos = datos;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public boolean isExitoso() {
        return exitoso;
    }

    public void setExitoso(boolean exitoso) {
        this.exitoso = exitoso;
    }

    @Override
    public String toString() {
        return "Mensaje{" +
                "operacion=" + operacion +
                ", datos=" + datos +
                ", mensaje='" + mensaje + '\'' +
                ", exitoso=" + exitoso +
                '}';
    }
}