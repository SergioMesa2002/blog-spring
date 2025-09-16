package com.sistema.blog.service;

import com.sistema.blog.model.Author;
import com.sistema.blog.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository repo;

    public AuthorServiceImpl(AuthorRepository repo) {
        this.repo = repo;
    }

    public List<Author> listar() { return repo.findAll(); }
    public Optional<Author> buscarPorId(Long id) { return repo.findById(id); }
    public Author guardar(Author author) { return repo.save(author); }
    public void eliminar(Long id) { repo.deleteById(id); }
}
