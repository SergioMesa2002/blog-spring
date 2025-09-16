package com.sistema.blog.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "posteo")
public class Posteo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String titulo;

    // 🔹 Relación con Author (muchos posts pueden ser de un autor)
    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    // 🔹 Relación con Comment (un post puede tener muchos comentarios)
    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comment> comments;

    // 🔹 Constructores
    public Posteo() {}

    public Posteo(Long id, String titulo, Author author) {
        this.id = id;
        this.titulo = titulo;
        this.author = author;
    }

    // 🔹 Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }

    public List<Comment> getComments() { return comments; }
    public void setComments(List<Comment> comments) { this.comments = comments; }
}
