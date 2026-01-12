package com.example.vidaplus.service;

import com.example.vidaplus.domain.Paciente;
import com.example.vidaplus.domain.Prontuario;
import com.example.vidaplus.dto.*;
import com.example.vidaplus.exceptions.ResourceNotFoundException;
import com.example.vidaplus.repository.PacienteRepository;
import com.example.vidaplus.repository.ProntuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProntuarioService {

    private final ProntuarioRepository prontuarioRepository;
    private final PacienteRepository pacienteRepository;

    public ProntuarioService(ProntuarioRepository prontuarioRepository, PacienteRepository pacienteRepository) {
        this.prontuarioRepository = prontuarioRepository;
        this.pacienteRepository = pacienteRepository;
    }

    @Transactional
    public ProntuarioResponseDTO create(ProntuarioRequestDTO request) {
        Paciente paciente = pacienteRepository.findByIdAndDeletedFalse(request.getPacienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Paciente não encontrado com ID: " + request.getPacienteId()));

        if (prontuarioRepository.findByPacienteId(request.getPacienteId()).isPresent()) {
            throw new IllegalArgumentException("Prontuário já existe para este paciente");
        }

        Prontuario prontuario = new Prontuario();
        prontuario.setPaciente(paciente);
        prontuario.setHistoricoMedico(request.getHistoricoMedico());
        prontuario.setAlergias(request.getAlergias());
        prontuario.setMedicamentosEmUso(request.getMedicamentosEmUso());
        prontuario.setObservacoes(request.getObservacoes());
        prontuario.setCreatedAt(Instant.now());
        prontuario.setUpdatedAt(Instant.now());

        Prontuario saved = prontuarioRepository.save(prontuario);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public ProntuarioResponseDTO getById(Long id) {
        Prontuario prontuario = prontuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prontuário não encontrado com ID: " + id));
        return mapToResponse(prontuario);
    }

    @Transactional(readOnly = true)
    public ProntuarioResponseDTO getByPacienteId(Long pacienteId) {
        Prontuario prontuario = prontuarioRepository.findByPacienteId(pacienteId)
                .orElseThrow(() -> new ResourceNotFoundException("Prontuário não encontrado para o paciente com ID: " + pacienteId));
        return mapToResponse(prontuario);
    }

    @Transactional(readOnly = true)
    public List<ProntuarioResponseDTO> getAll() {
        return prontuarioRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public ProntuarioResponseDTO update(Long id, ProntuarioRequestDTO request) {
        Prontuario prontuario = prontuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prontuário não encontrado com ID: " + id));

        if (request.getHistoricoMedico() != null) {
            prontuario.setHistoricoMedico(request.getHistoricoMedico());
        }
        if (request.getAlergias() != null) {
            prontuario.setAlergias(request.getAlergias());
        }
        if (request.getMedicamentosEmUso() != null) {
            prontuario.setMedicamentosEmUso(request.getMedicamentosEmUso());
        }
        if (request.getObservacoes() != null) {
            prontuario.setObservacoes(request.getObservacoes());
        }
        prontuario.setUpdatedAt(Instant.now());

        Prontuario updated = prontuarioRepository.save(prontuario);
        return mapToResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!prontuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Prontuário não encontrado com ID: " + id);
        }
        prontuarioRepository.deleteById(id);
    }

    private ProntuarioResponseDTO mapToResponse(Prontuario prontuario) {
        ProntuarioResponseDTO dto = new ProntuarioResponseDTO();
        dto.setId(prontuario.getId());
        dto.setPacienteId(prontuario.getPaciente().getId());
        dto.setNomePaciente(prontuario.getPaciente().getNome());
        dto.setHistoricoMedico(prontuario.getHistoricoMedico());
        dto.setAlergias(prontuario.getAlergias());
        dto.setMedicamentosEmUso(prontuario.getMedicamentosEmUso());
        dto.setObservacoes(prontuario.getObservacoes());
        dto.setCreatedAt(prontuario.getCreatedAt());
        dto.setUpdatedAt(prontuario.getUpdatedAt());
        return dto;
    }
}






