package com.sistema.blog.model;

public class Posteo {
    private Long id;
    private String titulo;
    private String autor;

    // 🔹 Constructor vacío (necesario para Spring y JSON)
    public Posteo() {
    }

    // 🔹 Constructor con parámetros (para inicializar posteos rápido)
    public Posteo(Long id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
    }

    // 🔹 Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}
