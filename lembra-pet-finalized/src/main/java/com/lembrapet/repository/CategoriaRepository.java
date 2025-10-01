package com.lembrapet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lembrapet.entity.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {}
