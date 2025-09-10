package com.sistema.blog.repository;

import com.sistema.blog.model.Posteo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PosteoRepository implements IPosteoRepository {

    private List<Posteo> posteos;

    public PosteoRepository() {
        this.posteos = new ArrayList<>();
        // Posteos de ejemplo
        posteos.add(new Posteo(1L, "Primer post", "Sergio"));
        posteos.add(new Posteo(2L, "Spring Boot Rocks!", "Ana"));
    }

    @Override
    public List<Posteo> findAll() {
        return posteos;
    }

    @Override
    public Posteo findById(Long id) {
        return posteos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void save(Posteo posteo) {
        posteos.add(posteo);
    }
}
