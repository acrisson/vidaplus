package com.example.vidaplus.domain;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class AuditLog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String action;
    private String entityName;
    private Long entityId;
    private java.time.Instant timestamp;
    private String details;
}

