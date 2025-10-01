package com.lembrapet.dto.response;

import lombok.Data;

@Data
public class UsuarioDtoResponse {
    private Long id;
    private String nome;
    private String email;
    private String telefone;
}
