package com.rancho.dao;

import com.rancho.modelo.Evento;
import com.rancho.modelo.TipoEvento;
import com.rancho.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// DAO para la entidad Evento en la base de datos
public class EventoDAO {
    // Atributo para la conexion a la base de datos
    private DatabaseConnection dbConnection;
    // Constructor
    public EventoDAO() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    // Metodo para insertar un evento
    public boolean insertar(Evento evento) throws SQLException {
        String sql = "INSERT INTO Evento (id_animal, tipo_evento, fecha_evento, estado, detalles) VALUES (?, ?, ?, ?, ?)";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet generatedKeys = null;
        
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            pstmt.setInt(1, evento.getIdAnimal());
            pstmt.setString(2, evento.getTipoEvento().name());
            pstmt.setDate(3, Date.valueOf(evento.getFechaEvento()));
            pstmt.setString(4, evento.getEstado());
            pstmt.setString(5, evento.getDetalles());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                generatedKeys = pstmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    evento.setIdEvento(generatedKeys.getInt(1));
                }
                return true;
            }
            
            return false;
        // Buenas practicas cerrar los recursos
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }
    // Metodo para buscar un evento por su id
    public Evento buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM Evento WHERE id_evento = ?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapearResultSetAEvento(rs);
            }
            
            return null;
        // Buenas practicas cerrar los recursos
        } finally {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }
    // Metodo para buscar todos los eventos de un animal
    public List<Evento> buscarPorAnimal(int idAnimal) throws SQLException {
        String sql = "SELECT * FROM Evento WHERE id_animal = ? ORDER BY fecha_evento DESC";
        List<Evento> eventos = new ArrayList<>();
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idAnimal);
            
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                eventos.add(mapearResultSetAEvento(rs));
            }
            
            return eventos;
        // Buenas practicas cerrar los recursos
        } finally {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }
    // Metodo para listar todos los eventos
    public List<Evento> listarTodos() throws SQLException {
        String sql = "SELECT * FROM Evento ORDER BY fecha_evento DESC";
        List<Evento> eventos = new ArrayList<>();
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                eventos.add(mapearResultSetAEvento(rs));
            }
            
            return eventos;
        // Buenas practicas cerrar los recursos
        } finally {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }
    // Metodo para actualizar un evento
    public boolean actualizar(Evento evento) throws SQLException {
        String sql = "UPDATE Evento SET id_animal=?, tipo_evento=?, fecha_evento=?, estado=?, detalles=? WHERE id_evento=?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setInt(1, evento.getIdAnimal());
            pstmt.setString(2, evento.getTipoEvento().name());
            pstmt.setDate(3, Date.valueOf(evento.getFechaEvento()));
            pstmt.setString(4, evento.getEstado());
            pstmt.setString(5, evento.getDetalles());
            pstmt.setInt(6, evento.getIdEvento());
            
            return pstmt.executeUpdate() > 0;
        // Buenas practicas cerrar los recursos
        } finally {
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }
    // Metodo para eliminar un evento
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM Evento WHERE id_evento = ?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = dbConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            return pstmt.executeUpdate() > 0;
        // Buenas practicas cerrar los recursos
        } finally {
            if (pstmt != null) pstmt.close();
            if (conn != null) dbConnection.closeConnection(conn);
        }
    }
    // Metodo para mapear un Resultado de la base de datos a un Evento
    private Evento mapearResultSetAEvento(ResultSet rs) throws SQLException {
        Evento evento = new Evento();
        
        evento.setIdEvento(rs.getInt("id_evento"));
        evento.setIdAnimal(rs.getInt("id_animal"));
        
        String tipoEventoStr = rs.getString("tipo_evento");
        try {
            evento.setTipoEvento(TipoEvento.valueOf(tipoEventoStr));
        } catch (IllegalArgumentException e) {
            evento.setTipoEvento(TipoEvento.VACUNACION);
        }
        // Crear un LocalDate a partir de la fecha
        Date fechaEvento = rs.getDate("fecha_evento");
        if (fechaEvento != null) {
            evento.setFechaEvento(fechaEvento.toLocalDate());
        }
        
        evento.setEstado(rs.getString("estado"));
        evento.setDetalles(rs.getString("detalles"));
        
        return evento;
    }
}