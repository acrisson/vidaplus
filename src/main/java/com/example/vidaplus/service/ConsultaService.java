package com.example.vidaplus.service;

import com.example.vidaplus.domain.Consulta;
import com.example.vidaplus.domain.Paciente;
import com.example.vidaplus.domain.Profissional;
import com.example.vidaplus.dto.*;
import com.example.vidaplus.exceptions.ResourceNotFoundException;
import com.example.vidaplus.repository.ConsultaRepository;
import com.example.vidaplus.repository.PacienteRepository;
import com.example.vidaplus.repository.ProfissionalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final ProfissionalRepository profissionalRepository;

    public ConsultaService(ConsultaRepository consultaRepository, PacienteRepository pacienteRepository, ProfissionalRepository profissionalRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.profissionalRepository = profissionalRepository;
    }

    @Transactional
    public ConsultaResponseDTO create(ConsultaRequestDTO request) {
        Paciente paciente = pacienteRepository.findByIdAndDeletedFalse(request.getPacienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Paciente não encontrado com ID: " + request.getPacienteId()));

        Profissional profissional = profissionalRepository.findById(request.getProfissionalId())
                .orElseThrow(() -> new ResourceNotFoundException("Profissional não encontrado com ID: " + request.getProfissionalId()));

        Consulta consulta = new Consulta();
        consulta.setPaciente(paciente);
        consulta.setProfissional(profissional);
        consulta.setDataHora(request.getDataHora());
        consulta.setTipo(request.getTipo());
        consulta.setStatus(request.getStatus());
        consulta.setObservacoes(request.getObservacoes());
        consulta.setMotivoConsulta(request.getMotivoConsulta());
        consulta.setCreatedAt(java.time.Instant.now());

        Consulta saved = consultaRepository.save(consulta);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public ConsultaResponseDTO getById(Long id) {
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Consulta não encontrada com ID: " + id));
        return mapToResponse(consulta);
    }

    @Transactional(readOnly = true)
    public List<ConsultaResponseDTO> getAll() {
        return consultaRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ConsultaResponseDTO> getByPacienteId(Long pacienteId) {
        return consultaRepository.findByPacienteId(pacienteId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ConsultaResponseDTO> getByProfissionalId(Long profissionalId) {
        return consultaRepository.findByProfissionalId(profissionalId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public ConsultaResponseDTO update(Long id, ConsultaRequestDTO request) {
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Consulta não encontrada com ID: " + id));

        if (request.getPacienteId() != null) {
            Paciente paciente = pacienteRepository.findByIdAndDeletedFalse(request.getPacienteId())
                    .orElseThrow(() -> new ResourceNotFoundException("Paciente não encontrado com ID: " + request.getPacienteId()));
            consulta.setPaciente(paciente);
        }

        if (request.getProfissionalId() != null) {
            Profissional profissional = profissionalRepository.findById(request.getProfissionalId())
                    .orElseThrow(() -> new ResourceNotFoundException("Profissional não encontrado com ID: " + request.getProfissionalId()));
            consulta.setProfissional(profissional);
        }

        if (request.getDataHora() != null) {
            consulta.setDataHora(request.getDataHora());
        }
        if (request.getTipo() != null) {
            consulta.setTipo(request.getTipo());
        }
        if (request.getStatus() != null) {
            consulta.setStatus(request.getStatus());
        }
        if (request.getObservacoes() != null) {
            consulta.setObservacoes(request.getObservacoes());
        }
        if (request.getMotivoConsulta() != null) {
            consulta.setMotivoConsulta(request.getMotivoConsulta());
        }

        Consulta updated = consultaRepository.save(consulta);
        return mapToResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!consultaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Consulta não encontrada com ID: " + id);
        }
        consultaRepository.deleteById(id);
    }

    private ConsultaResponseDTO mapToResponse(Consulta consulta) {
        ConsultaResponseDTO dto = new ConsultaResponseDTO();
        dto.setId(consulta.getId());
        dto.setPacienteId(consulta.getPaciente().getId());
        dto.setNomePaciente(consulta.getPaciente().getNome());
        dto.setProfissionalId(consulta.getProfissional().getId());
        dto.setNomeProfissional(consulta.getProfissional().getNome());
        dto.setDataHora(consulta.getDataHora());
        dto.setTipo(consulta.getTipo());
        dto.setStatus(consulta.getStatus());
        dto.setObservacoes(consulta.getObservacoes());
        dto.setMotivoConsulta(consulta.getMotivoConsulta());
        dto.setCreatedAt(consulta.getCreatedAt());
        return dto;
    }
}






