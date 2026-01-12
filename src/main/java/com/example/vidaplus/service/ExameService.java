package com.example.vidaplus.service;

import com.example.vidaplus.domain.Consulta;
import com.example.vidaplus.domain.Exame;
import com.example.vidaplus.dto.*;
import com.example.vidaplus.exceptions.ResourceNotFoundException;
import com.example.vidaplus.repository.ConsultaRepository;
import com.example.vidaplus.repository.ExameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExameService {

    private final ExameRepository exameRepository;
    private final ConsultaRepository consultaRepository;

    public ExameService(ExameRepository exameRepository, ConsultaRepository consultaRepository) {
        this.exameRepository = exameRepository;
        this.consultaRepository = consultaRepository;
    }

    @Transactional
    public ExameResponseDTO create(ExameRequestDTO request) {
        Consulta consulta = consultaRepository.findById(request.getConsultaId())
                .orElseThrow(() -> new ResourceNotFoundException("Consulta não encontrada com ID: " + request.getConsultaId()));

        Exame exame = new Exame();
        exame.setConsulta(consulta);
        exame.setNome(request.getNome());
        exame.setDescricao(request.getDescricao());
        exame.setDataSolicitacao(request.getDataSolicitacao());
        exame.setDataRealizacao(request.getDataRealizacao());
        exame.setStatus(request.getStatus());
        exame.setResultado(request.getResultado());
        exame.setObservacoes(request.getObservacoes());
        exame.setCreatedAt(java.time.Instant.now());

        Exame saved = exameRepository.save(exame);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public ExameResponseDTO getById(Long id) {
        Exame exame = exameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exame não encontrado com ID: " + id));
        return mapToResponse(exame);
    }

    @Transactional(readOnly = true)
    public List<ExameResponseDTO> getAll() {
        return exameRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ExameResponseDTO> getByConsultaId(Long consultaId) {
        return exameRepository.findByConsultaId(consultaId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public ExameResponseDTO update(Long id, ExameRequestDTO request) {
        Exame exame = exameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exame não encontrado com ID: " + id));

        if (request.getConsultaId() != null && !request.getConsultaId().equals(exame.getConsulta().getId())) {
            Consulta consulta = consultaRepository.findById(request.getConsultaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Consulta não encontrada com ID: " + request.getConsultaId()));
            exame.setConsulta(consulta);
        }

        if (request.getNome() != null) {
            exame.setNome(request.getNome());
        }
        if (request.getDescricao() != null) {
            exame.setDescricao(request.getDescricao());
        }
        if (request.getDataSolicitacao() != null) {
            exame.setDataSolicitacao(request.getDataSolicitacao());
        }
        if (request.getDataRealizacao() != null) {
            exame.setDataRealizacao(request.getDataRealizacao());
        }
        if (request.getStatus() != null) {
            exame.setStatus(request.getStatus());
        }
        if (request.getResultado() != null) {
            exame.setResultado(request.getResultado());
        }
        if (request.getObservacoes() != null) {
            exame.setObservacoes(request.getObservacoes());
        }

        Exame updated = exameRepository.save(exame);
        return mapToResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!exameRepository.existsById(id)) {
            throw new ResourceNotFoundException("Exame não encontrado com ID: " + id);
        }
        exameRepository.deleteById(id);
    }

    private ExameResponseDTO mapToResponse(Exame exame) {
        ExameResponseDTO dto = new ExameResponseDTO();
        dto.setId(exame.getId());
        dto.setConsultaId(exame.getConsulta().getId());
        dto.setNome(exame.getNome());
        dto.setDescricao(exame.getDescricao());
        dto.setDataSolicitacao(exame.getDataSolicitacao());
        dto.setDataRealizacao(exame.getDataRealizacao());
        dto.setStatus(exame.getStatus());
        dto.setResultado(exame.getResultado());
        dto.setObservacoes(exame.getObservacoes());
        dto.setCreatedAt(exame.getCreatedAt());
        return dto;
    }
}






