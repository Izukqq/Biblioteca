package com.untec.biblioteca.model.dao;

import com.untec.biblioteca.model.dto.UsuarioDTO;
import com.untec.biblioteca.utils.ConexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO implements IUsuarioDAO {

    @Override
    public UsuarioDTO login(String email, String password) throws Exception {
        UsuarioDTO usuario = null;
        String sql = "SELECT id, nombre, email, rol FROM usuarios WHERE email = ? AND password = ?";

        try (Connection con = ConexionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {

                    usuario = new UsuarioDTO();
                    usuario.setId(rs.getInt("id"));
                    usuario.setNombre(rs.getString("nombre"));
                    usuario.setEmail(rs.getString("email"));
                    usuario.setRol(rs.getString("rol"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en Login DAO: " + e.getMessage());
            throw e;
        }
        return usuario;
    }

    @Override
    public List<UsuarioDTO> listarConPrestamos() throws Exception {
        List<UsuarioDTO> lista = new ArrayList<>();
        String sql = "SELECT u.id, u.nombre, u.email, u.rol, COUNT(p.libro_id) AS total_libros " +
                "FROM usuarios u " +
                "LEFT JOIN prestamos p ON u.id = p.usuario_id AND p.estado = 'ACTIVO' " +
                "GROUP BY u.id, u.nombre, u.email, u.rol";

        try (Connection con = ConexionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                UsuarioDTO usuario = new UsuarioDTO();
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("email"));
                usuario.setRol(rs.getString("rol"));
                usuario.setTotalLibros(rs.getInt("total_libros"));
                lista.add(usuario);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar usuarios con préstamos: " + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public boolean crear(UsuarioDTO usuario) throws Exception {

        String sql = "INSERT INTO usuarios (Nombre, email, password, rol)" +
                "VALUES (? , ?, ?, 'ESTUDIANTE');";

        try (Connection con = ConexionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getPassword());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al crear usuario: " + e.getMessage());
            throw e;
        }
    }
}
