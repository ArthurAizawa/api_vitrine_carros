package com.example.demo.dto;

import java.time.LocalDateTime;

public record CarroResponse(
        Long id,
        String nome,
        String marca,
        Double preco,
        Integer ano,
        String imgUrl,
        UsuarioResumo anunciante,
        LocalDateTime criadoEm) {
}
