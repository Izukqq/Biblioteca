package com.untec.biblioteca.model.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import com.untec.biblioteca.model.dao.ILibroDAO;
import com.untec.biblioteca.model.dao.LibroDAO;
import com.untec.biblioteca.model.dto.LibroDTO;
import com.untec.biblioteca.model.dto.UsuarioDTO;

@WebServlet("/libros")
public class LibroServlet extends HttpServlet {
    private ILibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        action = (action == null) ? "listar" : action;

        UsuarioDTO user = (UsuarioDTO) request.getSession().getAttribute("usuarioLogueado");

        try {
            switch (action) {
                case "eliminar":
                    int idEliminar = Integer.parseInt(request.getParameter("id"));
                    libroDAO.eliminar(idEliminar);
                    response.sendRedirect("libros");
                    break;
                case "listar":
                default:
                    List<LibroDTO> lista = libroDAO.listarTodo();
                    int totalInventario = lista.stream().mapToInt(LibroDTO::getCantidad).sum();
                    request.setAttribute("libros", lista);
                    request.setAttribute("totalInventario", totalInventario);
                    request.getRequestDispatcher("catalogo.jsp").forward(request, response);
                    break;
                case "prestar":
                    int idPrestar = Integer.parseInt(request.getParameter("id"));
                    libroDAO.tramitarPrestamo(idPrestar, user.getId(), true);
                    response.sendRedirect("libros");
                    break;

                case "devolver":
                    int idDevolver = Integer.parseInt(request.getParameter("id"));
                    libroDAO.tramitarPrestamo(idDevolver, user.getId(), false);
                    if("ESTUDIANTE".equals(user.getRol())){
                        response.sendRedirect("perfil");
                    } else {
                        response.sendRedirect("libros");
                    }
                    break;
                case "reporte_usuarios":
                    List<LibroDTO> listaPrestamos = libroDAO.listarPrestamosDetallados();
                    request.setAttribute("prestamosActivos", listaPrestamos);
                    request.getRequestDispatcher("reporte_usuarios.jsp").forward(request, response);
                    break;

            }
        } catch (Exception e) {
            response.sendRedirect("error.jsp");
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        UsuarioDTO user = (UsuarioDTO) request.getSession().getAttribute("usuarioLogueado");

        if (user == null || !"ADMIN".equals(user.getRol())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "No tienes permiso para esto");
            return;
        }

        try {
            LibroDTO nuevo = new LibroDTO();
            nuevo.setTitulo(request.getParameter("titulo"));
            nuevo.setAutor(request.getParameter("autor"));
            nuevo.setIsbn(request.getParameter("isbn"));
            nuevo.setDisponible(true);

            int cant = Integer.parseInt(request.getParameter("cantidad"));
            nuevo.setCantidad(cant);

            libroDAO.crear(nuevo);
            response.sendRedirect("libros");
        } catch (Exception e) {
            response.sendRedirect("error.jsp");
        }
    }
}
