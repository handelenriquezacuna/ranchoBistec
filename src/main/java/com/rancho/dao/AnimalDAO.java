package com.rancho.dao;

import com.rancho.modelo.Animal;
import com.rancho.modelo.Evento;
import com.rancho.modelo.TipoEvento;
import com.rancho.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// DAO para la entidad Animal en la base de datos
public class AnimalDAO {
    // Atributos de la clase
    private DatabaseConnection dbConnection;
    private EventoDAO eventoDAO;

    // Constructor
    public AnimalDAO() {
        this.dbConnection = DatabaseConnection.getInstance();
        this.eventoDAO = new EventoDAO();
    }

    // Metodo para insertar un animal
    public boolean insertar(Animal animal) throws SQLException {
        String sql = "INSERT INTO Animal (identificacion, raza, sexo, fecha_nacimiento, " +
                    "peso_nacimiento, nombre, color_pelaje, notas, es_comprado, " +
                    "fecha_compra, hato_origen, fotografia) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet generatedKeys = null;
        
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            pstmt.setString(1, animal.getIdentificacion());
            pstmt.setString(2, animal.getRaza());
            pstmt.setString(3, animal.getSexo());
            pstmt.setDate(4, Date.valueOf(animal.getFechaNacimiento()));
            
            if (animal.getPesoNacimiento() != null) {
                pstmt.setDouble(5, animal.getPesoNacimiento());
            } else {
                pstmt.setNull(5, Types.DECIMAL);
            }
            
            pstmt.setString(6, animal.getNombre());
            pstmt.setString(7, animal.getColorPelaje());
            pstmt.setString(8, animal.getNotas());
            pstmt.setBoolean(9, animal.isEsComprado());
            
            if (animal.getFechaCompra() != null) {
                pstmt.setDate(10, Date.valueOf(animal.getFechaCompra()));
            } else {
                pstmt.setNull(10, Types.DATE);
            }
            
            pstmt.setString(11, animal.getHatoOrigen());
            pstmt.setString(12, animal.getFotografia());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                generatedKeys = pstmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    animal.setIdAnimal(generatedKeys.getInt(1));
                    
                    if (animal.isEsComprado()) {
                        Evento cuarentena = new Evento(animal.getIdAnimal(), 
                            TipoEvento.CUARENTENA, 
                            animal.getFechaCompra() != null ? animal.getFechaCompra() : LocalDate.now(),
                            "ACTIVA", 
                            "Cuarentena automática por compra del animal");
                        eventoDAO.insertar(cuarentena);
                    }
                }
                return true;
            }
            
            return false;
            
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }

    // Metodo para buscar un animal por su id
    public Animal buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM Animal WHERE id_animal = ?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Animal animal = mapearResultSetAAnimal(rs);
                animal.setEventos(eventoDAO.buscarPorAnimal(id));
                return animal;
            }
            
            return null;
            
        } finally {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }

    // Metodo para buscar un animal por su identificacion
    public Animal buscarPorIdentificacion(String identificacion) throws SQLException {
        String sql = "SELECT * FROM Animal WHERE identificacion = ?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, identificacion);
            
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Animal animal = mapearResultSetAAnimal(rs);
                animal.setEventos(eventoDAO.buscarPorAnimal(animal.getIdAnimal()));
                return animal;
            }
            
            return null;
            
        } finally {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }
    // Metodo para listar todos los animales
    public List<Animal> listarTodos() throws SQLException {
        String sql = "SELECT * FROM Animal ORDER BY identificacion";
        List<Animal> animales = new ArrayList<>();
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        // Enseñar animales de la base de datos
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Animal animal = mapearResultSetAAnimal(rs);
                animales.add(animal);
            }
            
            return animales;
        // Buenas practicas siempre cerrar los recursos
        } finally {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }

    // Metodo para actualizar un animal
    public boolean actualizar(Animal animal) throws SQLException {
        String sql = "UPDATE Animal SET identificacion=?, raza=?, sexo=?, fecha_nacimiento=?, " +
                    "peso_nacimiento=?, nombre=?, color_pelaje=?, notas=?, es_comprado=?, " +
                    "fecha_compra=?, hato_origen=?, fotografia=? WHERE id_animal=?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, animal.getIdentificacion());
            pstmt.setString(2, animal.getRaza());
            pstmt.setString(3, animal.getSexo());
            pstmt.setDate(4, Date.valueOf(animal.getFechaNacimiento()));
            
            if (animal.getPesoNacimiento() != null) {
                pstmt.setDouble(5, animal.getPesoNacimiento());
            } else {
                pstmt.setNull(5, Types.DECIMAL);
            }
            
            pstmt.setString(6, animal.getNombre());
            pstmt.setString(7, animal.getColorPelaje());
            pstmt.setString(8, animal.getNotas());
            pstmt.setBoolean(9, animal.isEsComprado());
            
            if (animal.getFechaCompra() != null) {
                pstmt.setDate(10, Date.valueOf(animal.getFechaCompra()));
            } else {
                pstmt.setNull(10, Types.DATE);
            }
            
            pstmt.setString(11, animal.getHatoOrigen());
            pstmt.setString(12, animal.getFotografia());
            pstmt.setInt(13, animal.getIdAnimal());
            
            return pstmt.executeUpdate() > 0;
        // Buenas practicas siempre cerrar los recursos
        } finally {
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }

    // Metodo para eliminar un animal
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM Animal WHERE id_animal = ?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            return pstmt.executeUpdate() > 0;
        // Buenas practicas siempre cerrar los recursos
        } finally {
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }

    // Metodo para mapear un Resultado de la base de datos a un Animal
    private Animal mapearResultSetAAnimal(ResultSet rs) throws SQLException {
        Animal animal = new Animal();
        
        animal.setIdAnimal(rs.getInt("id_animal"));
        animal.setIdentificacion(rs.getString("identificacion"));
        animal.setRaza(rs.getString("raza"));
        animal.setSexo(rs.getString("sexo"));
        
        Date fechaNacimiento = rs.getDate("fecha_nacimiento");
        if (fechaNacimiento != null) {
            animal.setFechaNacimiento(fechaNacimiento.toLocalDate());
        }
        
        Double peso = rs.getDouble("peso_nacimiento");
        if (!rs.wasNull()) {
            animal.setPesoNacimiento(peso);
        }
        
        animal.setNombre(rs.getString("nombre"));
        animal.setColorPelaje(rs.getString("color_pelaje"));
        animal.setNotas(rs.getString("notas"));
        animal.setEsComprado(rs.getBoolean("es_comprado"));
        
        Date fechaCompra = rs.getDate("fecha_compra");
        if (fechaCompra != null) {
            animal.setFechaCompra(fechaCompra.toLocalDate());
        }
        
        animal.setHatoOrigen(rs.getString("hato_origen"));
        animal.setFotografia(rs.getString("fotografia"));
        
        return animal;
    }
}