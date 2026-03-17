package com.untec.biblioteca.model.controller;

import com.untec.biblioteca.model.dao.ILibroDAO;
import com.untec.biblioteca.model.dao.LibroDAO;
import com.untec.biblioteca.model.dto.LibroDTO;
import com.untec.biblioteca.model.dto.UsuarioDTO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/perfil")
public class PerfilServlet extends HttpServlet {
    private ILibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        UsuarioDTO usuario = (UsuarioDTO) session.getAttribute("usuarioLogueado");

        if (usuario == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        try {
            List<LibroDTO> misLibros = libroDAO.listarPorUsuario(usuario.getId());
            request.setAttribute("misLibros", misLibros);

            request.getRequestDispatcher("perfil.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error500.jsp");
        }
    }
}