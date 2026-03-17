<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <%@ page isELIgnored="false" %>
            <!DOCTYPE html>
            <html>

            <head>
                <meta charset="UTF-8">
                <title>Mi Perfil - UNTEC</title>
                <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
            </head>

            <body class="bg-light">
                <nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
                    <div class="container">
                        <a class="navbar-brand" href="libros">Biblioteca UNTEC</a>
                        <div class="d-flex">
                            <span class="navbar-text me-3 text-white">
                                ${usuarioLogueado.nombre} (${usuarioLogueado.rol})
                            </span>
                            <a href="logout" class="btn btn-outline-danger btn-sm">Salir</a>
                        </div>
                    </div>
                </nav>

                <div class="container">
                    <div class="row">
                        <div class="col-md-4">
                            <div class="card shadow-sm mb-4">
                                <div class="card-header bg-primary text-white">
                                    <h5 class="mb-0">Mis Datos</h5>
                                </div>
                                <div class="card-body">
                                    <p><strong>Nombre:</strong> ${usuarioLogueado.nombre}</p>
                                    <p><strong>Email:</strong> ${usuarioLogueado.email}</p>
                                    <p><strong>Rol:</strong> <span class="badge bg-info">${usuarioLogueado.rol}</span>
                                    </p>
                                </div>
                            </div>
                            <a href="libros" class="btn btn-secondary w-100">Volver al Catálogo</a>
                        </div>

                        <div class="col-md-8">
                            <div class="card shadow-sm">
                                <div class="card-header bg-white">
                                    <h5 class="mb-0">Mis Préstamos Activos</h5>
                                </div>
                                <div class="card-body">
                                    <c:choose>
                                        <c:when test="${empty misLibros}">
                                            <div class="alert alert-warning">
                                                No tienes libros pendientes de devolución.
                                            </div>
                                        </c:when>
                                        <c:otherwise>
                                            <table class="table table-hover">
                                                <thead>
                                                    <tr>
                                                        <th>Título</th>
                                                        <th>Fecha Préstamo</th>
                                                        <th>Acción</th>
                                                    </tr>
                                                </thead>
                                                <tbody>
                                                    <c:forEach items="${misLibros}" var="l">
                                                        <tr>
                                                            <td>${l.titulo}</td>
                                                            <td>${l.fechaPrestamo}</td>
                                                            <td>
                                                                <a href="libros?action=devolver&id=${l.id}"
                                                                    class="btn btn-outline-primary btn-sm">
                                                                    Devolver Libro
                                                                </a>
                                                            </td>
                                                        </tr>
                                                    </c:forEach>
                                                </tbody>
                                            </table>
                                        </c:otherwise>
                                    </c:choose>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
            </body>

            </html>