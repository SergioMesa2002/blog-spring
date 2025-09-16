package com.sistema.blog.service;

import com.sistema.blog.model.Posteo;
import java.util.List;
import java.util.Optional;

public interface IServicePosteo {
    List<Posteo> listar();
    Optional<Posteo> buscarPorId(Long id);
    Posteo guardar(Posteo posteo);
    void eliminar(Long id);
}
