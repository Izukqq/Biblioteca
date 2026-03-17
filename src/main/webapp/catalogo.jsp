<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <%@ page isELIgnored="false" %>
            <!DOCTYPE html>
            <html>

            <head>
                <meta charset="UTF-8">
                <title>Catálogo - UNTEC</title>
                <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
            </head>

            <body class="bg-light">
                <nav class="navbar navbar-dark bg-dark mb-4 shadow">
                    <div class="container">
                        <span class="navbar-brand">UNTEC | <strong>${usuarioLogueado.rol}</strong>:
                            ${usuarioLogueado.nombre}</span>
                        <c:if test="${usuarioLogueado.rol == 'ESTUDIANTE'}">
                            <a href="perfil" class="btn btn-outline-info btn-sm me-3">Mi Perfil / Mis Préstamos</a>
                        </c:if>
                        <a href="logout" class="btn btn-outline-danger btn-sm">Cerrar Sesión</a>
                    </div>
                </nav>

                <div class="container">
                    <div class="d-flex justify-content-between align-items-center mb-3">
                        <h2 class="mb-0">Catálogo de Libros</h2>
                        <c:if test="${usuarioLogueado.rol == 'ADMIN'}">
                            <a href="libros?action=reporte_usuarios" class="btn btn-outline-info shadow-sm"> Ver
                                Préstamos Activos</a>
                            <button type="button" class="btn btn-primary shadow-sm" data-bs-toggle="modal"
                                data-bs-target="#modalNuevoLibro">
                                + Agregar Nuevo Libro
                            </button>
                        </c:if>
                    </div>
                    <div class="card shadow-sm border-0">
                        <table class="table table-hover mb-0">
                            <thead class="table-dark">
                                <tr>
                                    <th>ID</th>
                                    <th>Título</th>
                                    <th>Autor</th>
                                    <th>Stock</th>
                                    <th>Estado</th>
                                    <th>Acciones</th>
                                </tr>
                            </thead>
                            <tbody class="bg-white">
                                <c:forEach items="${libros}" var="l">
                                    <tr class="align-middle">
                                        <td>${l.id}</td>
                                        <td><strong>${l.titulo}</strong></td>
                                        <td>${l.autor}</td>
                                        <td><span class="badge bg-secondary">${l.cantidad}</span></td>
                                        <td>
                                            <%-- Lógica de Estado basada en Stock real --%>
                                                <c:choose>
                                                    <c:when test="${l.cantidad > 0}">
                                                        <span class="badge bg-success">Disponible</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge bg-danger">Agotado</span>
                                                    </c:otherwise>
                                                </c:choose>
                                        </td>
                                        <td>
                                            <div class="d-flex gap-1">
                                                <%-- Acciones Estudiante --%>
                                                    <c:if test="${usuarioLogueado.rol == 'ESTUDIANTE'}">
                                                        <c:choose>
                                                            <c:when test="${l.usuarioId == usuarioLogueado.id}">
                                                                <a href="libros?action=devolver&id=${l.id}"
                                                                    class="btn btn-sm btn-warning">Devolver</a>
                                                            </c:when>
                                                            <c:when test="${l.cantidad > 0}">
                                                                <a href="libros?action=prestar&id=${l.id}"
                                                                    class="btn btn-sm btn-primary">Pedir</a>
                                                            </c:when>
                                                        </c:choose>
                                                    </c:if>

                                                    <%-- Acciones Admin (Borrar corregido) --%>
                                                        <c:if test="${usuarioLogueado.rol == 'ADMIN'}">
                                                            <a href="libros?action=eliminar&id=${l.id}"
                                                                class="btn btn-sm btn-danger"
                                                                onclick="return confirm('¿Eliminar este libro?')">
                                                                Borrar
                                                            </a>
                                                        </c:if>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>

                <div class="modal fade" id="modalNuevoLibro" tabindex="-1" aria-hidden="true">
                    <div class="modal-dialog">
                        <div class="modal-content">
                            <div class="modal-header bg-primary text-white">
                                <h5 class="modal-title">Nuevo Registro UNTEC</h5>
                                <button type="button" class="btn-close btn-close-white"
                                    data-bs-dismiss="modal"></button>
                            </div>
                            <form action="libros" method="post">
                                <div class="modal-body">
                                    <div class="mb-3">
                                        <label class="form-label">Título</label>
                                        <input type="text" name="titulo" class="form-control" required>
                                    </div>
                                    <div class="mb-3">
                                        <label class="form-label">Autor</label>
                                        <input type="text" name="autor" class="form-control" required>
                                    </div>
                                    <div class="row">
                                        <div class="col-8 mb-3">
                                            <label class="form-label">ISBN</label>
                                            <input type="text" name="isbn" class="form-control" required>
                                        </div>
                                        <div class="col-4 mb-3">
                                            <label class="form-label">Cantidad</label>
                                            <input type="number" name="cantidad" class="form-control" value="1" min="1"
                                                required>
                                        </div>
                                    </div>
                                </div>
                                <div class="modal-footer">
                                    <button type="button" class="btn btn-secondary"
                                        data-bs-dismiss="modal">Cerrar</button>
                                    <button type="submit" class="btn btn-success">Guardar Libro</button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>

                <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
            </body>

            </html>