package Main;

// Import para las clases de inicio de servidor e interfaz grafica
import com.rancho.servidor.ServidorRancho;
import com.rancho.vista.VentanaPrincipal;

import javax.swing.*;

// Clase principal
public class Main {
    public static void main(String[] args) {
        // Si se proporciona el argumento "servidor", se inicia el servidor
        if (args.length > 0 && args[0].equals("servidor")) {
            System.out.println("Iniciando servidor...");
            ServidorRancho servidor = new ServidorRancho();
            // Detener el servidor al cerrar la aplicacion
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                System.out.println("\nDeteniendo servidor...");
                servidor.detener();
            }));
            // Iniciar el servidor
            servidor.iniciar();
        } else {
            // Si no se proporciona el argumento "servidor", se inicia la interfaz grafica
            SwingUtilities.invokeLater(() -> {
                new VentanaPrincipal().setVisible(true);
            });
        }
    }
}