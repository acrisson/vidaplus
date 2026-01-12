package com.example.vidaplus.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
public class ExameResponseDTO {
    private Long id;
    private Long consultaId;
    private String nome;
    private String descricao;
    private LocalDateTime dataSolicitacao;
    private LocalDateTime dataRealizacao;
    private String status;
    private String resultado;
    private String observacoes;
    private Instant createdAt;
}






