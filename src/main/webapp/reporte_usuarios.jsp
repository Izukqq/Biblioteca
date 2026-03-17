<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <!DOCTYPE html>
        <html>

        <head>
            <title>Gestión de Usuarios - Admin</title>
            <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        </head>

        <body class="bg-light">
            <div class="container mt-4">
                <h3>Libros actualmente en préstamo</h3>
                <table class="table table-striped shadow">
                    <thead class="table-dark">
                        <tr>
                            <th>Libro</th>
                            <th>Estudiante</th>
                            <th>Email</th>
                            <th>Fecha de Entrega</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${prestamosActivos}" var="p">
                            <tr>
                                <td>${p.titulo}</td>
                                <td>${p.usuarioInfo.nombre}</td>
                                <td>${p.usuarioInfo.email}</td>
                                <td>${p.fechaPrestamo}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <a href="libros" class="btn btn-secondary">Volver al catálogo</a>
            </div>
        </body>

        </html>