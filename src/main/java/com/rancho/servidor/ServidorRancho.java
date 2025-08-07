package com.rancho.servidor;

import com.rancho.controlador.ControladorServidor;
import com.rancho.modelo.Mensaje;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Clase para el servidor de la aplicacion
public class ServidorRancho {
    // Constantes
    private static final int PUERTO = 12345;
    // Configurable en el futuro para el maximo de clientes
    private static final int MAX_CLIENTES = 50;
    // Atributos
    private ServerSocket serverSocket;
    private ExecutorService executorService;
    private ControladorServidor controlador;
    private boolean ejecutando;
    // Constructor
    public ServidorRancho() {
        this.controlador = new ControladorServidor();
        this.executorService = Executors.newFixedThreadPool(MAX_CLIENTES);
        this.ejecutando = false;
    }

    // Metodo para iniciar el servidor
    public void iniciar() {
        try {
            serverSocket = new ServerSocket(PUERTO);
            ejecutando = true;
            // Imprimir informacion del servidor
            System.out.println("SERVIDOR RANCHO EL BUEN BISTEC");
            System.out.println("Servidor iniciado en puerto " + PUERTO);
            System.out.println("Esperando conexiones de clientes");
            System.out.println("Máximo de clientes concurrentes: " + MAX_CLIENTES);
            System.out.println("**********************************");
            // Bucle para aceptar conexiones
            while (ejecutando) {
                try {
                    Socket clienteSocket = serverSocket.accept();
                    System.out.println("Nueva conexión desde: " + 
                                     clienteSocket.getInetAddress().getHostAddress());
                    
                    ManejadorCliente manejador = new ManejadorCliente(clienteSocket, controlador);
                    executorService.submit(manejador);
                    
                } catch (IOException e) {
                    if (ejecutando) {
                        System.err.println("Error aceptando conexión: " + e.getMessage());
                    }
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error iniciando servidor: " + e.getMessage());
        // En caso de error, detener el servidor
        } finally {
            detener();
        }
    }
    // Metodo para detener el servidor
    public void detener() {
        ejecutando = false;
        
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
            
            if (executorService != null && !executorService.isShutdown()) {
                executorService.shutdown();
            }
            
            System.out.println("Servidor detenido correctamente");
            
        } catch (IOException e) {
            System.err.println("Error cerrando servidor: " + e.getMessage());
        }
    }
    // Metodo principal del servidor
    public static void main(String[] args) {
        ServidorRancho servidor = new ServidorRancho();
        // Detener el servidor al cerrar la aplicacion
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nDeteniendo servidor...");
            servidor.detener();
        }));
        
        servidor.iniciar();
    }
}
// Clase para manejar las conexiones de los clientes se realizo en un sola clase para facilitar la corrida en Bash y paralelo
class ManejadorCliente implements Runnable {
    private Socket clienteSocket;
    private ObjectInputStream entrada;
    private ObjectOutputStream salida;
    private ControladorServidor controlador;
    private String clienteIP;
    // Constructor
    public ManejadorCliente(Socket clienteSocket, ControladorServidor controlador) {
        this.clienteSocket = clienteSocket;
        this.controlador = controlador;
        this.clienteIP = clienteSocket.getInetAddress().getHostAddress();
    }

    @Override
    public void run() {
        try {
            salida = new ObjectOutputStream(clienteSocket.getOutputStream());
            entrada = new ObjectInputStream(clienteSocket.getInputStream());
            
            System.out.println("Cliente " + clienteIP + " conectado y listo para comunicación");
            // Bucle para recibir y enviar mensajes
            Mensaje mensaje;
            while ((mensaje = (Mensaje) entrada.readObject()) != null) {
                System.out.println("Cliente " + clienteIP + " - Operación: " + 
                                 mensaje.getOperacion());
                
                Mensaje respuesta = controlador.procesarMensaje(mensaje);
                salida.writeObject(respuesta);
                salida.flush();
                
                System.out.println("Cliente " + clienteIP + " - Respuesta enviada: " + 
                                 (respuesta.isExitoso() ? "EXITOSA" : "ERROR"));
            }
            
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Cliente " + clienteIP + " desconectado: " + e.getMessage());
        // En caso de error, cerrar la conexión
        } finally {
            cerrarConexion();
        }
    }
    // Metodo para cerrar la conexion con el cliente
    private void cerrarConexion() {
        try {
            if (entrada != null) {
                entrada.close();
            }
            if (salida != null) {
                salida.close();
            }
            if (clienteSocket != null && !clienteSocket.isClosed()) {
                clienteSocket.close();
            }
            System.out.println("Conexión con cliente " + clienteIP + " cerrada correctamente");
        } catch (IOException e) {
            System.err.println("Error cerrando conexión con cliente " + clienteIP + ": " + 
                              e.getMessage());
        }
    }
}