package com.untec.biblioteca.model.dto;
import java.io.Serializable;

public class LibroDTO implements Serializable {
    private String titulo;
    private String autor;
    private int id;
    private int isbn;
    private boolean disponible;

    public LibroDTO() {}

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

    public int getIsbn(){
        return isbn;
    }
    
    public void setIsbn(int isbn){
        this.isbn = isbn;
    }
    

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
