package com.jogo.model.dto;

public record PersonagemResponseDTO(
        Long id,
        String nome,
        String classe,
        int nivel,
        int pontosDeVida
) {}
