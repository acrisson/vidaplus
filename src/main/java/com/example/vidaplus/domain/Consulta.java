package com.example.vidaplus.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "consulta")
@Getter
@Setter
public class Consulta {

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
    private String tipo; // PRESENCIAL, TELEMEDICINA

    @Column(nullable = false, length = 50)
    private String status; // AGENDADA, CONCLUIDA, CANCELADA

    @Lob
    @Column(columnDefinition = "TEXT")
    private String observacoes;

    @Column(length = 200)
    private String motivoConsulta;

    @OneToMany(mappedBy = "consulta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Exame> exames;

    @Column(name = "created_at")
    private java.time.Instant createdAt = java.time.Instant.now();
}






