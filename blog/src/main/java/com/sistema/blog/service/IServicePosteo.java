package com.sistema.blog.service;

import com.sistema.blog.model.Posteo;
import java.util.List;

public interface IServicePosteo {
    List<Posteo> findAll();
    Posteo findById(Long id);
    void save(Posteo posteo);
}
