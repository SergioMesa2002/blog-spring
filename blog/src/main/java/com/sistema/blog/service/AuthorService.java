package com.sistema.blog.service;

import com.sistema.blog.model.Author;
import java.util.List;
import java.util.Optional;

public interface AuthorService {
    List<Author> listar();
    Optional<Author> buscarPorId(Long id);
    Author guardar(Author author);
    void eliminar(Long id);
}
