package com.sistema.blog.service;

import com.sistema.blog.model.Posteo;
import com.sistema.blog.repository.IPosteoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PosteoService implements IServicePosteo {

    private final IPosteoRepository repo;

    public PosteoService(IPosteoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Posteo> listar() {
        return repo.findAll();
    }

    @Override
    public Optional<Posteo> buscarPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    public Posteo guardar(Posteo posteo) {
        return repo.save(posteo);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
