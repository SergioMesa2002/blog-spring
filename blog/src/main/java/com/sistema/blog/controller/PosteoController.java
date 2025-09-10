package com.sistema.blog.controller;

import com.sistema.blog.model.Posteo;
import com.sistema.blog.service.IServicePosteo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posteos")
public class PosteoController {

    private final IServicePosteo posteoService;

    public PosteoController(IServicePosteo posteoService) {
        this.posteoService = posteoService;
    }

    // GET /posteos
    @GetMapping
    public List<Posteo> getAllPosteos() {
        return posteoService.findAll();
    }

    // GET /posteos/{id}
    @GetMapping("/{id}")
    public Posteo getPosteoById(@PathVariable Long id) {
        return posteoService.findById(id);
    }

    // POST /posteos/crear
    @PostMapping("/crear")
    public String crearPosteo(@RequestBody Posteo posteo) {
        posteoService.save(posteo);
        return "Posteo creado con éxito ✅";
    }
}
