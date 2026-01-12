package com.example.vidaplus.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "prontuario")
@Getter
@Setter
public class Prontuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "paciente_id", unique = true, nullable = false)
    private Paciente paciente;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String historicoMedico;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String alergias;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String medicamentosEmUso;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String observacoes;

    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at")
    private Instant updatedAt = Instant.now();
}
