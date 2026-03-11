package com.untec.biblioteca.model.dao;

import java.util.List;
import com.untec.biblioteca.model.dto.LibroDTO;

public interface ILibroDAO {
    
    public List<LibroDTO> listarTodo() throws Exception;
    public LibroDTO buscarPorId(int id) throws Exception;
    public boolean crear(LibroDTO libro) throws Exception;
    public boolean actualizar(LibroDTO libro) throws Exception;
    public boolean eliminar(int id) throws Exception;
}
