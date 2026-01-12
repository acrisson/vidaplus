package com.example.vidaplus.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "exame")
@Getter
@Setter
public class Exame {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "consulta_id", nullable = false)
    private Consulta consulta;

    @Column(nullable = false, length = 200)
    private String nome;

    @Column(length = 500)
    private String descricao;

    @Column(nullable = false)
    private LocalDateTime dataSolicitacao;

    @Column
    private LocalDateTime dataRealizacao;

    @Column(nullable = false, length = 50)
    private String status; // SOLICITADO, REALIZADO, CANCELADO

    @Lob
    @Column(columnDefinition = "TEXT")
    private String resultado;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String observacoes;

    @Column(name = "created_at")
    private java.time.Instant createdAt = java.time.Instant.now();
}






