package com.untec.biblioteca.model.dao;

import java.util.List;
import com.untec.biblioteca.model.dto.LibroDTO;

public interface ILibroDAO {

    public List<LibroDTO> listarTodo() throws Exception;

    public List<LibroDTO> listarPrestamosDetallados() throws Exception;

    public List<LibroDTO> listarPorUsuario(int idUsuario) throws Exception;

    public LibroDTO buscarPorId(int id) throws Exception;

    public boolean crear(LibroDTO libro) throws Exception;

    public boolean actualizar(LibroDTO libro) throws Exception;

    public boolean eliminar(int id) throws Exception;

    public boolean cambiarEstado(int idLibro, boolean disponible, Integer usuarioId) throws Exception;

    public boolean tramitarPrestamo(int idLibro, int usuarioId, boolean esPrestamo) throws Exception;

}
