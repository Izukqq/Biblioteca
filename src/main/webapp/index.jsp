<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <%@ page isELIgnored="false" %>

            <!DOCTYPE html>
            <html>

            <head>
                <meta charset="" UTF-8>
                <title>UNTEC - Login</title>
                <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
            </head>

            <body class="bg-light">
                <div class="container mt-5">
                    <div class="row justify-content-center">
                        <div class="col-md-4 card shadow p-4">
                            <h3 class="text-center mb-4"> Biblioteca UNTEC</h3>
                            <c:if test="${not empty errorLogin}">
                                <div class="alert alert-danger alert-dismissible fade show" role="alert">
                                    ${errorLogin}
                                    <button type="button" class="btn-close" data-bs-dismiss="alert"
                                        aria-label="Close"></button>
                                </div>
                            </c:if>
                            <form action="login" method="post">
                                <div class="mb-3">
                                    <label class="form-label">Email</label>
                                    <input type="email" name="email" class="form-control" required>
                                </div>
                                <div class="mb--3">
                                    <label class="form-label">Contraseña</label>
                                    <input type="password" name="password" class="form-control" required>
                                </div>
                                <button type="submit" class="btn btn-primary w-100">Entrar</button>
                                <div class="text-center mt-3">
                                    <p>¿Eres nuevo? <a href="registro">Crea tu cuenta aquí</a></p>
                                </div>
                            </form>
                        </div>

                    </div>
                </div>
            </body>
            </head>

            </html>