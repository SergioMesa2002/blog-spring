package com.sistema.blog.controller;

import com.sistema.blog.model.Author;
import com.sistema.blog.service.AuthorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Author> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Author obtener(@PathVariable Long id) {
        return service.buscarPorId(id).orElse(null);
    }

    @PostMapping
    public Author crear(@RequestBody Author author) {
        return service.guardar(author);
    }

    @PutMapping("/{id}")
    public Author actualizar(@PathVariable Long id, @RequestBody Author author) {
        author.setId(id);
        return service.guardar(author);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
