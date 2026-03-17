package com.untec.biblioteca.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;


@WebFilter(urlPatterns = {"/libros", "/catalogo.jsp"})
public class SecurityFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response; 
        String path = req.getRequestURI().substring(req.getContextPath().length());

        if (path.equals("/index.jsp") || path.equals("/login") || path.equals("/registro") || path.equals("/registro.jsp")) {
            chain.doFilter(request, response); // Déjalos pasar
            return;
        }
        HttpSession session = req.getSession(false);
        boolean loggedIn = (session != null && session.getAttribute("usuarioLogueado") != null);

        if (loggedIn) {
          
            chain.doFilter(request, response);
        } else {
           
            req.setAttribute("error", "Debes iniciar sesión para acceder.");
            req.getRequestDispatcher("index.jsp").forward(req, res);
        }
    
        
    }

}