package com.lembrapet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lembrapet.entity.Notificacao;

public interface NotificacaoRepository extends JpaRepository<Notificacao, Long> {}
