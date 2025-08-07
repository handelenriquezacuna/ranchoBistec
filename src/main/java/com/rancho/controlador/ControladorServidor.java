package com.rancho.controlador;

import com.rancho.dao.AnimalDAO;
import com.rancho.dao.EventoDAO;
import com.rancho.modelo.Animal;
import com.rancho.modelo.Evento;
import com.rancho.modelo.Mensaje;

import java.sql.SQLException;
import java.util.List;

// Metodo para procesar los mensajes recibidos del cliente y devolver una respuesta a servidor

public class ControladorServidor {
    // DAO para acceder a la base de datos
    private AnimalDAO animalDAO;
    private EventoDAO eventoDAO;

    // Constructor
    public ControladorServidor() {
        this.animalDAO = new AnimalDAO();
        this.eventoDAO = new EventoDAO();
    }

    // Mensaje para procesar los mensajes recibidos del cliente
    public Mensaje procesarMensaje(Mensaje mensajeRecibido) {
        try {
            switch (mensajeRecibido.getOperacion()) {
                case REGISTRAR_ANIMAL:
                    return registrarAnimal((Animal) mensajeRecibido.getDatos());
                
                case BUSCAR_ANIMAL_ID:
                    return buscarAnimalPorId((Integer) mensajeRecibido.getDatos());
                
                case BUSCAR_ANIMAL_IDENTIFICACION:
                    return buscarAnimalPorIdentificacion((String) mensajeRecibido.getDatos());
                
                case LISTAR_ANIMALES:
                    return listarAnimales();
                
                case ACTUALIZAR_ANIMAL:
                    return actualizarAnimal((Animal) mensajeRecibido.getDatos());
                
                case ELIMINAR_ANIMAL:
                    return eliminarAnimal((Integer) mensajeRecibido.getDatos());
                
                case REGISTRAR_EVENTO:
                    return registrarEvento((Evento) mensajeRecibido.getDatos());
                
                case BUSCAR_EVENTOS_ANIMAL:
                    return buscarEventosPorAnimal((Integer) mensajeRecibido.getDatos());
                
                case LISTAR_EVENTOS:
                    return listarEventos();
                
                default:
                    return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                                     "Operación no reconocida", false);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error en el servidor: " + e.getMessage(), false);
        }
    }

    // Mensaje para registrar animal
    private Mensaje registrarAnimal(Animal animal) {
        try {
            boolean resultado = animalDAO.insertar(animal);
            if (resultado) {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_EXITOSA, 
                                 "Animal registrado exitosamente");
            } else {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                                 "No se pudo registrar el animal", false);
            }
        } catch (SQLException e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de base de datos: " + e.getMessage(), false);
        }
    }

    // Mensaje para buscar animal
    private Mensaje buscarAnimalPorId(Integer id) {
        try {
            Animal animal = animalDAO.buscarPorId(id);
            if (animal != null) {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_EXITOSA, animal);
            } else {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                                 "Animal no encontrado", false);
            }
        } catch (SQLException e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de base de datos: " + e.getMessage(), false);
        }
    }

    // Mensaje para buscar animal por id
    private Mensaje buscarAnimalPorIdentificacion(String identificacion) {
        try {
            Animal animal = animalDAO.buscarPorIdentificacion(identificacion);
            if (animal != null) {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_EXITOSA, animal);
            } else {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                                 "Animal no encontrado", false);
            }
        } catch (SQLException e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de base de datos: " + e.getMessage(), false);
        }
    }

    // Mensaje para listar animales
    private Mensaje listarAnimales() {
        try {
            List<Animal> animales = animalDAO.listarTodos();
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_EXITOSA, animales);
        } catch (SQLException e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de base de datos: " + e.getMessage(), false);
        }
    }

    // Mensaje para actualizar animal
    private Mensaje actualizarAnimal(Animal animal) {
        try {
            boolean resultado = animalDAO.actualizar(animal);
            if (resultado) {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_EXITOSA, 
                                 "Animal actualizado exitosamente");
            } else {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                                 "No se pudo actualizar el animal", false);
            }
        } catch (SQLException e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de base de datos: " + e.getMessage(), false);
        }
    }
    // Mensaje para eliminar animal
    private Mensaje eliminarAnimal(Integer id) {
        try {
            boolean resultado = animalDAO.eliminar(id);
            if (resultado) {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_EXITOSA, 
                                 "Animal eliminado exitosamente");
            } else {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                                 "No se pudo eliminar el animal", false);
            }
        } catch (SQLException e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de base de datos: " + e.getMessage(), false);
        }
    }
    // Mensaje para registrar evento
    private Mensaje registrarEvento(Evento evento) {
        try {
            boolean resultado = eventoDAO.insertar(evento);
            if (resultado) {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_EXITOSA, 
                                 "Evento registrado exitosamente");
            } else {
                return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                                 "No se pudo registrar el evento", false);
            }
        } catch (SQLException e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de base de datos: " + e.getMessage(), false);
        }
    }
    // Mensaje para buscar eventos por animal
    private Mensaje buscarEventosPorAnimal(Integer idAnimal) {
        try {
            List<Evento> eventos = eventoDAO.buscarPorAnimal(idAnimal);
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_EXITOSA, eventos);
        } catch (SQLException e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de base de datos: " + e.getMessage(), false);
        }
    }
    // Mensaje para listar eventos
    private Mensaje listarEventos() {
        try {
            List<Evento> eventos = eventoDAO.listarTodos();
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_EXITOSA, eventos);
        } catch (SQLException e) {
            return new Mensaje(Mensaje.TipoOperacion.RESPUESTA_ERROR, 
                             "Error de base de datos: " + e.getMessage(), false);
        }
    }
}