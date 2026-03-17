package com.untec.biblioteca.model.dao;

import java.util.List;

import com.untec.biblioteca.model.dto.UsuarioDTO;

public interface IUsuarioDAO {

    public UsuarioDTO login(String email, String password) throws Exception;

    public boolean crear(UsuarioDTO usuario) throws Exception;

    public List<UsuarioDTO> listarConPrestamos() throws Exception;
}
