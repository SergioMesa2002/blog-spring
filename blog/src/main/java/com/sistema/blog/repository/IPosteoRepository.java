package com.sistema.blog.repository;

import com.sistema.blog.model.Posteo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPosteoRepository extends JpaRepository<Posteo, Long> {
}
