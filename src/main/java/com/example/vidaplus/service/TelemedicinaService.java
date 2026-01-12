package com.example.vidaplus.service;

import com.example.vidaplus.domain.Paciente;
import com.example.vidaplus.domain.Profissional;
import com.example.vidaplus.domain.Telemedicina;
import com.example.vidaplus.dto.*;
import com.example.vidaplus.exceptions.ResourceNotFoundException;
import com.example.vidaplus.repository.PacienteRepository;
import com.example.vidaplus.repository.ProfissionalRepository;
import com.example.vidaplus.repository.TelemedicinaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TelemedicinaService {

    private final TelemedicinaRepository telemedicinaRepository;
    private final PacienteRepository pacienteRepository;
    private final ProfissionalRepository profissionalRepository;

    public TelemedicinaService(TelemedicinaRepository telemedicinaRepository, PacienteRepository pacienteRepository, ProfissionalRepository profissionalRepository) {
        this.telemedicinaRepository = telemedicinaRepository;
        this.pacienteRepository = pacienteRepository;
        this.profissionalRepository = profissionalRepository;
    }

    @Transactional
    public TelemedicinaResponseDTO create(TelemedicinaRequestDTO request) {
        Paciente paciente = pacienteRepository.findByIdAndDeletedFalse(request.getPacienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Paciente não encontrado com ID: " + request.getPacienteId()));

        Profissional profissional = profissionalRepository.findById(request.getProfissionalId())
                .orElseThrow(() -> new ResourceNotFoundException("Profissional não encontrado com ID: " + request.getProfissionalId()));

        Telemedicina telemedicina = new Telemedicina();
        telemedicina.setPaciente(paciente);
        telemedicina.setProfissional(profissional);
        telemedicina.setDataHora(request.getDataHora());
        telemedicina.setStatus(request.getStatus());
        telemedicina.setLinkVideo(request.getLinkVideo());
        telemedicina.setObservacoes(request.getObservacoes());
        telemedicina.setMotivoConsulta(request.getMotivoConsulta());
        telemedicina.setDuracaoMinutos(request.getDuracaoMinutos());
        telemedicina.setCreatedAt(java.time.Instant.now());

        Telemedicina saved = telemedicinaRepository.save(telemedicina);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public TelemedicinaResponseDTO getById(Long id) {
        Telemedicina telemedicina = telemedicinaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Telemedicina não encontrada com ID: " + id));
        return mapToResponse(telemedicina);
    }

    @Transactional(readOnly = true)
    public List<TelemedicinaResponseDTO> getAll() {
        return telemedicinaRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TelemedicinaResponseDTO> getByPacienteId(Long pacienteId) {
        return telemedicinaRepository.findByPacienteId(pacienteId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TelemedicinaResponseDTO> getByProfissionalId(Long profissionalId) {
        return telemedicinaRepository.findByProfissionalId(profissionalId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public TelemedicinaResponseDTO update(Long id, TelemedicinaRequestDTO request) {
        Telemedicina telemedicina = telemedicinaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Telemedicina não encontrada com ID: " + id));

        if (request.getPacienteId() != null) {
            Paciente paciente = pacienteRepository.findByIdAndDeletedFalse(request.getPacienteId())
                    .orElseThrow(() -> new ResourceNotFoundException("Paciente não encontrado com ID: " + request.getPacienteId()));
            telemedicina.setPaciente(paciente);
        }

        if (request.getProfissionalId() != null) {
            Profissional profissional = profissionalRepository.findById(request.getProfissionalId())
                    .orElseThrow(() -> new ResourceNotFoundException("Profissional não encontrado com ID: " + request.getProfissionalId()));
            telemedicina.setProfissional(profissional);
        }

        if (request.getDataHora() != null) {
            telemedicina.setDataHora(request.getDataHora());
        }
        if (request.getStatus() != null) {
            telemedicina.setStatus(request.getStatus());
        }
        if (request.getLinkVideo() != null) {
            telemedicina.setLinkVideo(request.getLinkVideo());
        }
        if (request.getObservacoes() != null) {
            telemedicina.setObservacoes(request.getObservacoes());
        }
        if (request.getMotivoConsulta() != null) {
            telemedicina.setMotivoConsulta(request.getMotivoConsulta());
        }
        if (request.getDuracaoMinutos() != null) {
            telemedicina.setDuracaoMinutos(request.getDuracaoMinutos());
        }

        Telemedicina updated = telemedicinaRepository.save(telemedicina);
        return mapToResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!telemedicinaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Telemedicina não encontrada com ID: " + id);
        }
        telemedicinaRepository.deleteById(id);
    }

    private TelemedicinaResponseDTO mapToResponse(Telemedicina telemedicina) {
        TelemedicinaResponseDTO dto = new TelemedicinaResponseDTO();
        dto.setId(telemedicina.getId());
        dto.setPacienteId(telemedicina.getPaciente().getId());
        dto.setNomePaciente(telemedicina.getPaciente().getNome());
        dto.setProfissionalId(telemedicina.getProfissional().getId());
        dto.setNomeProfissional(telemedicina.getProfissional().getNome());
        dto.setDataHora(telemedicina.getDataHora());
        dto.setStatus(telemedicina.getStatus());
        dto.setLinkVideo(telemedicina.getLinkVideo());
        dto.setObservacoes(telemedicina.getObservacoes());
        dto.setMotivoConsulta(telemedicina.getMotivoConsulta());
        dto.setDuracaoMinutos(telemedicina.getDuracaoMinutos());
        dto.setCreatedAt(telemedicina.getCreatedAt());
        return dto;
    }
}






