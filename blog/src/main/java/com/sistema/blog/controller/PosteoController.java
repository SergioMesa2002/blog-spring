package com.sistema.blog.controller;

import com.sistema.blog.model.Posteo;
import com.sistema.blog.service.IServicePosteo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posteos")
public class PosteoController {

    private final IServicePosteo service;

    public PosteoController(IServicePosteo service) {
        this.service = service;
    }

    @GetMapping
    public List<Posteo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Posteo obtenerPorId(@PathVariable Long id) {
        return service.buscarPorId(id).orElse(null);
    }

    @PostMapping
    public Posteo crear(@RequestBody Posteo posteo) {
        return service.guardar(posteo);
    }

    @PutMapping("/{id}")
    public Posteo actualizar(@PathVariable Long id, @RequestBody Posteo posteo) {
        posteo.setId(id);
        return service.guardar(posteo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
