package com.example.vidaplus.repository;

import com.example.vidaplus.domain.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
    List<Consulta> findByPacienteId(Long pacienteId);
    List<Consulta> findByProfissionalId(Long profissionalId);
    List<Consulta> findByDataHoraBetween(LocalDateTime start, LocalDateTime end);
    List<Consulta> findByStatus(String status);
}






