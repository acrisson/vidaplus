package com.example.vidaplus.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ExameRequestDTO {
    @NotNull(message = "ID da consulta é obrigatório")
    private Long consultaId;

    @NotBlank(message = "Nome do exame é obrigatório")
    private String nome;

    private String descricao;

    @NotNull(message = "Data de solicitação é obrigatória")
    private LocalDateTime dataSolicitacao;

    private LocalDateTime dataRealizacao;

    @NotBlank(message = "Status é obrigatório")
    private String status;

    private String resultado;
    private String observacoes;
}






