package com.example.vidaplus.repository;

import com.example.vidaplus.domain.Profissional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfissionalRepository extends JpaRepository<Profissional, Long> {
    Optional<Profissional> findByEmail(String email);
    List<Profissional> findByEspecialidade(String especialidade);
    List<Profissional> findByTipo(String tipo);
    boolean existsByEmail(String email);
    boolean existsByCrm(String crm);
}






