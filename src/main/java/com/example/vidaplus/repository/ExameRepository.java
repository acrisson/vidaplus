package com.example.vidaplus.repository;

import com.example.vidaplus.domain.Exame;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExameRepository extends JpaRepository<Exame, Long> {
    List<Exame> findByConsultaId(Long consultaId);
    List<Exame> findByStatus(String status);
}






