package com.example.vidaplus.repository;

import com.example.vidaplus.domain.Telemedicina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TelemedicinaRepository extends JpaRepository<Telemedicina, Long> {
    List<Telemedicina> findByPacienteId(Long pacienteId);
    List<Telemedicina> findByProfissionalId(Long profissionalId);
    List<Telemedicina> findByDataHoraBetween(LocalDateTime start, LocalDateTime end);
    List<Telemedicina> findByStatus(String status);
}






