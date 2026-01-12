package com.example.vidaplus.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TelemedicinaRequestDTO {
    @NotNull(message = "ID do paciente é obrigatório")
    private Long pacienteId;

    @NotNull(message = "ID do profissional é obrigatório")
    private Long profissionalId;

    @NotNull(message = "Data e hora são obrigatórias")
    private LocalDateTime dataHora;

    @NotNull(message = "Status é obrigatório")
    private String status;

    private String linkVideo;
    private String observacoes;
    private String motivoConsulta;
    private Integer duracaoMinutos;
}






