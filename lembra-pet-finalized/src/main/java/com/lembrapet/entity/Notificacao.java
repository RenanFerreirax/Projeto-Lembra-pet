package com.lembrapet.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "notificacoes")
public class Notificacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mensagem;
    private String tipo;
    private LocalDateTime dataEnvio;
    private Integer status;

    @ManyToOne
    @JoinColumn(name = "lembrete_id")
    private Lembrete lembrete;
}
