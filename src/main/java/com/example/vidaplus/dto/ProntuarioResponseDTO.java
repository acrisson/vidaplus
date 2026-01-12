package com.example.vidaplus.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class ProntuarioResponseDTO {
    private Long id;
    private Long pacienteId;
    private String nomePaciente;
    private String historicoMedico;
    private String alergias;
    private String medicamentosEmUso;
    private String observacoes;
    private Instant createdAt;
    private Instant updatedAt;
}






