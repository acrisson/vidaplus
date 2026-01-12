package com.example.vidaplus.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
public class TelemedicinaResponseDTO {
    private Long id;
    private Long pacienteId;
    private String nomePaciente;
    private Long profissionalId;
    private String nomeProfissional;
    private LocalDateTime dataHora;
    private String status;
    private String linkVideo;
    private String observacoes;
    private String motivoConsulta;
    private Integer duracaoMinutos;
    private Instant createdAt;
}






