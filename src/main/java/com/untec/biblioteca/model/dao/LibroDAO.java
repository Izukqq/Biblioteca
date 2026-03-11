package com.untec.biblioteca.model.dao;

import com.untec.biblioteca.model.dto.LibroDTO;
import com.untec.biblioteca.utils.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO implements ILibroDAO{

    @Override
    public List<LibroDTO> listarTodo() throws Exception { 
        List<LibroDTO> lista = new ArrayList<>();
        String sql = "SELECT id, titulo, autor, ISBN, disponible FROM libros"; 

        try (Connection con = ConexionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                LibroDTO libro = new LibroDTO();
                libro.setId(rs.getInt("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setIsbn(rs.getInt("isbn"));
                libro.setDisponible(rs.getBoolean("disponible"));
                lista.add(libro);
            }
        }return lista;

    } 

    @Override
    public LibroDTO buscarPorId(int id) throws Exception {
        LibroDTO libro = null;
        String sql ="SELECT * FROM libros Where id = ?";
        
        try (Connection con = ConexionDB.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            
                ps.setInt(1,id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()){
                        libro =new LibroDTO();
                        libro.setId(rs.getInt("id"));
                        libro.setTitulo(rs.getString("titulo"));
                        libro.setAutor(rs.getString("autor"));
                        libro.setDisponible(rs.getBoolean("disponible"));
                    }
                }
            }return libro;

    }

    @Override
    public boolean crear(LibroDTO libro) throws Exception {
    return false;
    }

    @Override
    public boolean actualizar(LibroDTO libro) throws Exception {
    return false;
    }

    @Override
    public boolean eliminar(int id) throws Exception {
    return false;
    }
    
}
    

