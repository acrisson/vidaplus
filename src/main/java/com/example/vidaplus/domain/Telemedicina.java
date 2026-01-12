package com.example.vidaplus.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "telemedicina")
@Getter
@Setter
public class Telemedicina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "profissional_id", nullable = false)
    private Profissional profissional;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Column(nullable = false, length = 50)
    private String status; // AGENDADA, EM_ANDAMENTO, CONCLUIDA, CANCELADA

    @Column(length = 200)
    private String linkVideo;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String observacoes;

    @Column(length = 200)
    private String motivoConsulta;

    @Column(name = "duracao_minutos")
    private Integer duracaoMinutos;

    @Column(name = "created_at")
    private java.time.Instant createdAt = java.time.Instant.now();
}






