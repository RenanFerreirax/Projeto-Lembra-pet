package com.lembrapet.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LembreteDtoResponse {
    private Long id;
    private String titulo;
    private String descricao;
    private LocalDateTime dataHora;
    private Integer status;
    private String categoriaNome;
    private String usuarioNome;
}
