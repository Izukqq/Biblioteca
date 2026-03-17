<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
    <!DOCTYPE html>
    <html>

    <head>
        <title>500 - Error de Sistema</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>

    <body class="bg-white">
        <div class="container mt-5 text-center">
            <div class="p-5 mb-4 bg-danger text-white rounded-3 shadow">
                <h1 class="display-4">Error 500</h1>
                <p class="lead">Tenemos un problema técnico en la Biblioteca.</p>
                <hr class="my-4">
                <p>Nuestro equipo de bibliotecarios digitales ya está trabajando para solucionarlo.</p>
            </div>

            <div class="accordion mt-4" id="accordionError">
                <div class="accordion-item">
                    <h2 class="accordion-header">
                        <button class="accordion-button collapsed text-muted" type="button" data-bs-toggle="collapse"
                            data-bs-target="#collapseOne">
                            Ver detalles técnicos (Solo para administradores)
                        </button>
                    </h2>
                    <div id="collapseOne" class="accordion-collapse collapse" data-bs-parent="#accordionError">
                        <div class="accordion-body text-start bg-light">
                            <code>${pageContext.errorData.throwable}</code>
                        </div>
                    </div>
                </div>
            </div>
            <a href="index.jsp" class="btn btn-outline-secondary mt-4">Regresar al Inicio</a>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>

    </html>