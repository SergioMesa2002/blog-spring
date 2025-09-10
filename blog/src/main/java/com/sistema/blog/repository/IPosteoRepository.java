package com.sistema.blog.repository;

import com.sistema.blog.model.Posteo;
import java.util.List;

public interface IPosteoRepository {
    List<Posteo> findAll();
    Posteo findById(Long id);
    void save(Posteo posteo);
}
