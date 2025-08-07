package com.rancho.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

// Clase para manejar la conexión a la base de datos
// Construccion de Singleton para la base de datos
public class DatabaseConnection {
    // Atributos
    private static DatabaseConnection instance;
    private Properties properties;
    // Constructor
    private DatabaseConnection() {
        loadProperties();
    }
    // Metodos para obtener la instancia de la base de datos
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }
    // Metodo para cargar las propiedades de la base de datos
    private void loadProperties() {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("database.properties")) {
            if (input == null) {
                throw new RuntimeException("No se pudo encontrar database.properties");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Error cargando database.properties", e);
        }
    }
    // Metodo para obtener la conexion a la base de datos
    public Connection getConnection() throws SQLException {
        try {
            Class.forName(properties.getProperty("db.driver"));
            return DriverManager.getConnection(
                properties.getProperty("db.url"),
                properties.getProperty("db.username"),
                properties.getProperty("db.password")
            );
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver de base de datos no encontrado", e);
        }
    }
    // Metodo para cerrar la conexion a la base de datos
    public void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error cerrando conexión: " + e.getMessage());
            }
        }
    }
}