package com.lembrapet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lembrapet.entity.Lembrete;
import java.util.List;

public interface LembreteRepository extends JpaRepository<Lembrete, Long> {
    List<Lembrete> findByUsuarioId(Long usuarioId);
}
