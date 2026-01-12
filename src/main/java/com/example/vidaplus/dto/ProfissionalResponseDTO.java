package com.example.vidaplus.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfissionalResponseDTO {
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String crm;
    private String especialidade;
    private String tipo;
    private EnderecoDTO endereco;
}






