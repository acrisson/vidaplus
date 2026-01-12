package com.example.vidaplus.repository;

import com.example.vidaplus.domain.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PatientRepository extends JpaRepository<Paciente, Long> {

    Optional<Paciente> findByIdAndDeletedFalse(Long id);

    Page<Paciente> findByNomeContainingIgnoreCaseAndDeletedFalse(String nome, Pageable pageable);
}
