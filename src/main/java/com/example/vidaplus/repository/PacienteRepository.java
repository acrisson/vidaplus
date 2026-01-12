package com.example.vidaplus.repository;

import com.example.vidaplus.domain.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    Optional<Paciente> findByIdAndDeletedFalse(Long id);
    List<Paciente> findByDeletedFalse();
    boolean existsByCpf(String cpf);
    boolean existsByEmail(String email);
}






