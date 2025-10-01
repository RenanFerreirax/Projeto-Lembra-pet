package com.lembrapet.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NotificacaoDtoResponse {
    private Long id;
    private String mensagem;
    private String tipo;
    private LocalDateTime dataEnvio;
    private Integer status;
    private Long lembreteId;
}
