package com.example.vidaplus.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
public class ConsultaResponseDTO {
    private Long id;
    private Long pacienteId;
    private String nomePaciente;
    private Long profissionalId;
    private String nomeProfissional;
    private LocalDateTime dataHora;
    private String tipo;
    private String status;
    private String observacoes;
    private String motivoConsulta;
    private Instant createdAt;
}






