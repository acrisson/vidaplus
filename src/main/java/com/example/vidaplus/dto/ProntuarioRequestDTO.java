package com.example.vidaplus.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProntuarioRequestDTO {
    @NotNull(message = "ID do paciente é obrigatório")
    private Long pacienteId;
    private String historicoMedico;
    private String alergias;
    private String medicamentosEmUso;
    private String observacoes;
}






