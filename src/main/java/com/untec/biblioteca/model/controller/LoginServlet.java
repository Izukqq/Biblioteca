package com.untec.biblioteca.model.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import com.untec.biblioteca.model.dao.IUsuarioDAO;
import com.untec.biblioteca.model.dao.UsuarioDAO;
import com.untec.biblioteca.model.dto.UsuarioDTO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private IUsuarioDAO usuarioDAO = new UsuarioDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String pass = request.getParameter("password");

        try {
            UsuarioDTO usuario = usuarioDAO.login(email, pass);

            if (usuario != null) {
                HttpSession session = request.getSession();
                session.setAttribute("usuarioLogueado", usuario);

                response.sendRedirect("libros");
            } else {
                request.setAttribute("errorLogin", "Email o contraseña incorrectos");
                request.getRequestDispatcher("index.jsp").forward(request, response);
            }

        } catch (Exception e) {
            response.sendRedirect("error.jsp");
        }
    }
}