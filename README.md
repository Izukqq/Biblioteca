# Biblioteca UNTEC - Sistema de Gestión de Préstamos

Bienvenido al sistema de gestión de la Biblioteca UNTEC. Esta aplicación web permite administrar el inventario de libros, gestionar registros de usuarios y controlar el flujo de préstamos y devoluciones en tiempo real, asegurando la integridad del stock físico mediante una arquitectura robusta.

## Resumen de Arquitectura y Tecnologías

Este proyecto ha sido desarrollado bajo una Arquitectura Maven, aplicando el patrón de diseño Modelo-Vista-Controlador (MVC) para garantizar un código mantenible y escalable.

* El Modelo (Datos y Persistencia): Implementamos DAOs y DTOs para desacoplar la lógica de negocio del transporte de datos. Utilizamos el patrón Singleton para la conexión con PostgreSQL y, mediante `PreparedStatement`, implementamos sentencias preparadas para mitigar ataques de inyección SQL. Se utiliza una tabla intermedia de `prestamos` para manejar relaciones N:M entre usuarios y libros.
* El Controlador (Lógica de Tráfico): Empleamos Servlets de Jakarta EE, los cuales gestionan peticiones HTTP (GET/POST). La aplicación administra sesiones de usuario con una expiración automática de 30 minutos configurada en el `web.xml`.
* La Vista (Interfaz Dinámica):** Utilizamos archivos JSP junto con JSTL y Expression Language (EL) para renderizar datos dinámicos, eliminando el uso de scriptlets. El diseño responsivo se apoya en Bootstrap 5.
* Seguridad:** Implementamos un Filtro (SecurityFilter) como interceptor para verificar la existencia de sesiones activas y permisos de rol (`ADMIN` vs `ESTUDIANTE`) antes de procesar cualquier solicitud protegida.

---

## Instalación y Despliegue

### Requisitos Previos
* Java JDK 17 o superior.
* Apache Maven instalado.
* PostgreSQL 14 o superior.
* Apache Tomcat 10 (compatible con Jakarta EE 10).

### 1. Configuración de la Base de Datos
Ejecuta los siguientes scripts en tu servidor PostgreSQL para crear la estructura necesaria:


CREATE TABLE usuarios (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100),
    rol VARCHAR(20) -- 'ADMIN' o 'ESTUDIANTE'
);

-- Tabla de Libros
CREATE TABLE libros (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(200),
    autor VARCHAR(100),
    isbn VARCHAR(20),
    cantidad INT DEFAULT 1,
    disponible BOOLEAN DEFAULT TRUE
);

-- Tabla de Préstamos (Relacional)
CREATE TABLE prestamos (
    id SERIAL PRIMARY KEY,
    libro_id INT REFERENCES libros(id),
    usuario_id INT REFERENCES usuarios(id),
    fecha_prestamo DATE DEFAULT CURRENT_DATE,
    estado VARCHAR(20) DEFAULT 'ACTIVO'
);