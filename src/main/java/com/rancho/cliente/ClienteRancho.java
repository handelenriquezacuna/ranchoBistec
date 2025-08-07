package com.rancho.cliente;

import com.rancho.modelo.Animal;
import com.rancho.modelo.Evento;
import com.rancho.modelo.Mensaje;

import java.io.*;
import java.net.Socket;
import java.util.List;

// Clinte Rancho de la aplicacion para comunicacion con el servidor

public class ClienteRancho {
    // Variables de configuracion
    private static final String SERVIDOR_HOST = "localhost";
    private static final int SERVIDOR_PUERTO = 12345;
    
    private Socket socket;
    private ObjectOutputStream salida;
    private ObjectInputStream entrada;
    private boolean conectado;

    public ClienteRancho() {
        this.conectado = false;
    }
    // Metodo para conectar al servidor y establecer la conexion
    public boolean conectar() {
        try {
            socket = new Socket(SERVIDOR_HOST, SERVIDOR_PUERTO);
            salida = new ObjectOutputStream(socket.getOutputStream());
            entrada = new ObjectInputStream(socket.getInputStream());
            conectado = true;
            
            System.out.println("Conectado al servidor en " + SERVIDOR_HOST + ":" + SERVIDOR_PUERTO);
            return true;
            
        } catch (IOException e) {
            System.err.println("Error conectando al servidor: " + e.getMessage());
            return false;
        }
    }
    // Metodo para desconectar del servidor
    public void desconectar() {
        conectado = false;
        try {
            if (entrada != null) {
                entrada.close();
            }
            if (salida != null) {
                salida.close();
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
            System.out.println("Desconectado del servidor");
        } catch (IOException e) {
            System.err.println("Error desconectando del servidor: " + e.getMessage());
        }
    }
    // Metodo para verificar si el cliente esta conectado
    public boolean isConectado() {
        return conectado;
    }
    // Metodo para enviar mensajes al servidor
    private Mensaje enviarMensaje(Mensaje mensaje) throws IOException, ClassNotFoundException {
        if (!conectado) {
            throw new IOException("No hay conexión con el servidor");
        }
        
        salida.writeObject(mensaje);
        salida.flush();
        
        return (Mensaje) entrada.readObject();
    }

    // Metodo para registrar un animal
    public Mensaje registrarAnimal(Animal animal) {
        try {
            Mensaje mensaje = new Mensaje(Mensaje.TipoOperacion.REGISTRAR_ANIMAL, animal);
            return enviarMensaje(mensaje);
        } catch (Exception e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de comunicación: " + e.getMessage(), false);
        }
    }

    // Metodo para buscar un animal por su id
    public Mensaje buscarAnimalPorId(int id) {
        try {
            Mensaje mensaje = new Mensaje(Mensaje.TipoOperacion.BUSCAR_ANIMAL_ID, id);
            return enviarMensaje(mensaje);
        } catch (Exception e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de comunicación: " + e.getMessage(), false);
        }
    }

    // Metodo para buscar un animal por su identificacion
    public Mensaje buscarAnimalPorIdentificacion(String identificacion) {
        try {
            Mensaje mensaje = new Mensaje(Mensaje.TipoOperacion.BUSCAR_ANIMAL_IDENTIFICACION, identificacion);
            return enviarMensaje(mensaje);
        } catch (Exception e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de comunicación: " + e.getMessage(), false);
        }
    }

    // Metodo para listar todos los animales registrados
    public List<Animal> listarAnimales() {
        try {
            Mensaje mensaje = new Mensaje(Mensaje.TipoOperacion.LISTAR_ANIMALES, null);
            Mensaje respuesta = enviarMensaje(mensaje);
            
            if (respuesta.isExitoso()) {
                return (List<Animal>) respuesta.getDatos();
            } else {
                System.err.println("Error listando animales: " + respuesta.getMensaje());
                return null;
            }
        } catch (Exception e) {
            System.err.println("Error de comunicación: " + e.getMessage());
            return null;
        }
    }

    // Metodos para actualizar animal
    public Mensaje actualizarAnimal(Animal animal) {
        try {
            Mensaje mensaje = new Mensaje(Mensaje.TipoOperacion.ACTUALIZAR_ANIMAL, animal);
            return enviarMensaje(mensaje);
        } catch (Exception e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de comunicación: " + e.getMessage(), false);
        }
    }

    // Metodo para eliminar un animal
    public Mensaje eliminarAnimal(int id) {
        try {
            Mensaje mensaje = new Mensaje(Mensaje.TipoOperacion.ELIMINAR_ANIMAL, id);
            return enviarMensaje(mensaje);
        } catch (Exception e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de comunicación: " + e.getMessage(), false);
        }
    }

    // Metodo para registrar un evento
    public Mensaje registrarEvento(Evento evento) {
        try {
            Mensaje mensaje = new Mensaje(Mensaje.TipoOperacion.REGISTRAR_EVENTO, evento);
            return enviarMensaje(mensaje);
        } catch (Exception e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de comunicación: " + e.getMessage(), false);
        }
    }

    // Metodo para buscar eventos por animal
    public List<Evento> buscarEventosPorAnimal(int idAnimal) {
        try {
            Mensaje mensaje = new Mensaje(Mensaje.TipoOperacion.BUSCAR_EVENTOS_ANIMAL, idAnimal);
            Mensaje respuesta = enviarMensaje(mensaje);
            
            if (respuesta.isExitoso()) {
                return (List<Evento>) respuesta.getDatos();
            } else {
                System.err.println("Error buscando eventos: " + respuesta.getMensaje());
                return null;
            }
        } catch (Exception e) {
            System.err.println("Error de comunicación: " + e.getMessage());
            return null;
        }
    }

    // Metodo para listar todos los eventos
    public List<Evento> listarEventos() {
        try {
            Mensaje mensaje = new Mensaje(Mensaje.TipoOperacion.LISTAR_EVENTOS, null);
            Mensaje respuesta = enviarMensaje(mensaje);
            
            if (respuesta.isExitoso()) {
                return (List<Evento>) respuesta.getDatos();
            } else {
                System.err.println("Error listando eventos: " + respuesta.getMensaje());
                return null;
            }
        } catch (Exception e) {
            System.err.println("Error de comunicación: " + e.getMessage());
            return null;
        }
    }
}