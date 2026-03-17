package com.untec.biblioteca.model.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import com.untec.biblioteca.model.dao.IUsuarioDAO;
import com.untec.biblioteca.model.dao.UsuarioDAO;
import com.untec.biblioteca.model.dto.UsuarioDTO;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {
    private IUsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("registro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        UsuarioDTO nuevoUsuario = new UsuarioDTO();
        nuevoUsuario.setNombre(request.getParameter("nombre"));
        nuevoUsuario.setEmail(request.getParameter("email"));
        nuevoUsuario.setPassword(request.getParameter("password"));

        try {
            if (usuarioDAO.crear(nuevoUsuario)) {
                response.sendRedirect("index.jsp?msj= Cuenta creada con exito");
            } else {
                response.sendRedirect("index.jsp?msj= No se pudo crear la cuenta");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("registro.jsp?err= El correo ya esa registrado");
        }
    }
}
