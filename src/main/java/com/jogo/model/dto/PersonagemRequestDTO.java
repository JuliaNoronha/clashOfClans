package com.jogo.model.dto;

public record PersonagemRequestDTO(
   String nome,
   String classe,
   int nivel,
   int pontosDeVida
) {}
