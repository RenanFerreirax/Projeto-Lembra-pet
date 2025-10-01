package com.lembrapet.dto.request;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Data
public class LembreteDtoRequest {
    @NotBlank
    private String titulo;
    private String descricao;
    private LocalDateTime dataHora;
    private Integer status;
    // correct property names for mapping
    private Long categoriaId;
    private Long usuarioId;
}
