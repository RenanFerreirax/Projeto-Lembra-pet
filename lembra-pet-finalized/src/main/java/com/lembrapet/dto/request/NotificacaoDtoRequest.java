package com.lembrapet.dto.request;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NotificacaoDtoRequest {
    private String mensagem;
    private String tipo;
    private LocalDateTime dataEnvio;
    private Integer status;
    private Long lembreteId;
}
