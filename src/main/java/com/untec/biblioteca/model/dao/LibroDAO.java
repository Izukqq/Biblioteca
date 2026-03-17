package com.untec.biblioteca.model.dao;

import com.untec.biblioteca.model.dto.LibroDTO;
import com.untec.biblioteca.model.dto.UsuarioDTO;
import com.untec.biblioteca.utils.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO implements ILibroDAO {

    @Override
    public List<LibroDTO> listarTodo() throws Exception {
        System.out.println("DEBUG: Entrando a listarTodo...");
        List<LibroDTO> lista = new ArrayList<>();
        String sql = "SELECT id, titulo, autor, isbn, disponible, cantidad, usuario_id FROM libros";

        try (Connection con = ConexionDB.getConexion()) {
            System.out.println("DEBUG: Conexión obtenida en DAO.");

            try (PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    LibroDTO libro = new LibroDTO();
                    libro.setId(rs.getInt("id"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setAutor(rs.getString("autor"));
                    libro.setIsbn(rs.getString("isbn"));
                    libro.setDisponible(rs.getBoolean("disponible"));
                    libro.setUsuarioId(rs.getObject("usuario_id") != null ? rs.getInt("usuario_id") : null);
                    libro.setCantidad(rs.getInt("cantidad"));
                    lista.add(libro);
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw e;
            }
        }
        return lista;

    }

    @Override
    public LibroDTO buscarPorId(int id) throws Exception {
        LibroDTO libro = null;
        String sql = "SELECT * FROM libros Where id = ?";

        try (Connection con = ConexionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    libro = new LibroDTO();
                    libro.setId(rs.getInt("id"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setAutor(rs.getString("autor"));
                    libro.setDisponible(rs.getBoolean("disponible"));
                }
            }
        }
        return libro;

    }

    @Override
    public boolean crear(LibroDTO libro) throws Exception {

        String sql = "INSERT INTO libros (titulo, autor, isbn, disponible, cantidad) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getIsbn());
            ps.setBoolean(4, libro.isDisponible());
            ps.setInt(5, libro.getCantidad());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(LibroDTO libro) throws Exception {

        boolean actualizado = false;
        String sql = "UPDATE libros SET titulo = ?, autor = ?, disponible = ? where id = ?";

        try (Connection con = ConexionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setBoolean(3, libro.isDisponible());
            ps.setInt(4, libro.getId());

            if (ps.executeUpdate() > 0) {
                actualizado = true;
            }
        }
        return actualizado;
    }

    @Override
    public boolean eliminar(int id) throws Exception {
        boolean eliminado = false;
        String sql = "DELETE FROM libros WHERE id = ?";

        try (Connection con = ConexionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {
                eliminado = true;
            }
        }
        return eliminado;
    }

    @Override
    public boolean cambiarEstado(int idLibro, boolean disponible, Integer usuarioId) throws Exception {
        String sql = "UPDATE libros SET disponible = ?, usuario_id = ? WHERE id = ?";

        try (Connection con = ConexionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBoolean(1, disponible);

            if (usuarioId != null) {
                ps.setInt(2, usuarioId);

            } else {
                ps.setNull(2, java.sql.Types.INTEGER);
            }
            ps.setInt(3, idLibro);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean tramitarPrestamo(int idLibro, int idUsuario, boolean esPrestamo) throws Exception {
        String sqlUpdateStock;
        String sqlPrestamo;
        Connection con = null;

        try {
            con = ConexionDB.getConexion();
            con.setAutoCommit(false);

            if (esPrestamo) {
                // Lógica para prestar un libro
                sqlUpdateStock = "UPDATE libros SET cantidad = cantidad - 1 WHERE id = ? AND cantidad > 0";
                sqlPrestamo = "INSERT INTO prestamos (libro_id, usuario_id, estado, fecha_prestamo) VALUES (?, ?, 'ACTIVO', CURRENT_DATE)";

                try (PreparedStatement psStock = con.prepareStatement(sqlUpdateStock);
                        PreparedStatement psPrestamo = con.prepareStatement(sqlPrestamo)) {

                    psStock.setInt(1, idLibro);
                    int stockUpdated = psStock.executeUpdate();

                    if (stockUpdated > 0) {
                        psPrestamo.setInt(1, idLibro);
                        psPrestamo.setInt(2, idUsuario);
                        psPrestamo.executeUpdate();
                    } else {
                        // Si no se actualizó el stock, hacer rollback y salir
                        con.rollback();
                        return false;
                    }
                }
            } else {
                // Lógica para devolver un libro
                sqlUpdateStock = "UPDATE libros SET cantidad = cantidad + 1 WHERE id = ?";
                sqlPrestamo = "UPDATE prestamos SET estado = 'DEVUELTO' WHERE libro_id = ? AND usuario_id = ? AND estado = 'ACTIVO'";

                try (PreparedStatement psStock = con.prepareStatement(sqlUpdateStock);
                        PreparedStatement psDevolucion = con.prepareStatement(sqlPrestamo)) {

                    psStock.setInt(1, idLibro);
                    int stockUpdated = psStock.executeUpdate();

                    if (stockUpdated > 0) {
                        psDevolucion.setInt(1, idLibro);
                        psDevolucion.setInt(2, idUsuario);
                        psDevolucion.executeUpdate();
                    } else {
                        con.rollback();
                        return false;
                    }
                }
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            if (con != null) {
                con.rollback();
            }
            throw e; // O maneja la excepción como prefieras
        } finally {
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }
        }
    }

    public List<LibroDTO> listarPorUsuario(int idUsuario) throws Exception {
        List<LibroDTO> lista = new ArrayList<>();
        String sql = "SELECT l.id, l.titulo, l.autor, l.isbn, l.disponible, p.fecha_prestamo " +
                     "FROM prestamos p " +
                     "JOIN libros l ON p.libro_id = l.id " +
                     "WHERE p.usuario_id = ? AND p.estado = 'ACTIVO'";

        try (Connection con = ConexionDB.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    LibroDTO libro = new LibroDTO();
                    libro.setId(rs.getInt("id"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setAutor(rs.getString("autor"));
                    libro.setIsbn(rs.getString("isbn"));
                    libro.setDisponible(rs.getBoolean("disponible"));

                    if (rs.getDate("fecha_prestamo") != null) {
                        libro.setFechaPrestamo(rs.getDate("fecha_prestamo").toLocalDate());
                    }
                    lista.add(libro);
                }
            }
        }
        return lista;
    }

    public List<LibroDTO> listarPrestamosDetallados() throws Exception {
    List<LibroDTO> lista = new ArrayList<>();
    String sql = "SELECT l.titulo, p.fecha_prestamo, u.nombre, u.email " +
                 "FROM prestamos p " +
                 "JOIN libros l ON p.libro_id = l.id " +
                 "JOIN usuarios u ON p.usuario_id = u.id " +
                 "WHERE p.estado = 'ACTIVO'";

    try (Connection con = ConexionDB.getConexion();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            LibroDTO l = new LibroDTO();
            l.setTitulo(rs.getString("titulo"));
            l.setFechaPrestamo(rs.getDate("fecha_prestamo").toLocalDate());
            
            UsuarioDTO u = new UsuarioDTO();
            u.setNombre(rs.getString("nombre"));
            u.setEmail(rs.getString("email"));
            l.setUsuarioInfo(u); 
            lista.add(l);
        }
    }
    return lista;
}
}
