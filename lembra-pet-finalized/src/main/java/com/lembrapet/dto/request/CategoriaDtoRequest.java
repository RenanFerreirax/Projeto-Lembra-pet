package com.lembrapet.dto.request;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class CategoriaDtoRequest {
    @NotBlank
    private String nome;
    private String descricao;
}
