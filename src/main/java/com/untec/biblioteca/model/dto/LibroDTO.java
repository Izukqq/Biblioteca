package com.untec.biblioteca.model.dto;

import java.io.Serializable;
import java.time.LocalDate;

public class LibroDTO implements Serializable {
    private Integer usuarioId;
    private String titulo;
    private String autor;
    private int id;
    private String isbn;
    private boolean disponible;
    private LocalDate fechaPrestamo;
    private int cantidad;
    private UsuarioDTO usuarioInfo;

    public LibroDTO() {
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setUsuarioInfo(UsuarioDTO u) {
        this.usuarioInfo = u;
    }

    public UsuarioDTO getUsuarioInfo() {
        return usuarioInfo;
    }

}
