package com.sistema.blog.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comment")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String text;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    // 🔹 Relación con Posteo (muchos comentarios pertenecen a un post)
    @ManyToOne
    @JoinColumn(name = "post_id", nullable = false)
    private Posteo post;

    // Constructores
    public Comment() {}
    public Comment(Long id, String text, LocalDateTime createdAt, Posteo post) {
        this.id = id;
        this.text = text;
        this.createdAt = createdAt;
        this.post = post;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Posteo getPost() { return post; }
    public void setPost(Posteo post) { this.post = post; }
}
