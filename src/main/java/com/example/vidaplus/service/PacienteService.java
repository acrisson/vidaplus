package com.example.vidaplus.service;

import com.example.vidaplus.domain.Endereco;
import com.example.vidaplus.domain.Paciente;
import com.example.vidaplus.dto.*;
import com.example.vidaplus.exceptions.ResourceNotFoundException;
import com.example.vidaplus.repository.EnderecoRepository;
import com.example.vidaplus.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;
    private final EnderecoRepository enderecoRepository;

    public PacienteService(PacienteRepository pacienteRepository, EnderecoRepository enderecoRepository) {
        this.pacienteRepository = pacienteRepository;
        this.enderecoRepository = enderecoRepository;
    }

    @Transactional
    public PacienteResponseDTO create(PacienteRequestDTO request) {
        if (pacienteRepository.existsByCpf(request.getCpf())) {
            throw new IllegalArgumentException("CPF já cadastrado: " + request.getCpf());
        }
        if (pacienteRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado: " + request.getEmail());
        }

        Paciente paciente = new Paciente();
        paciente.setNome(request.getNome());
        paciente.setEmail(request.getEmail());
        paciente.setCpf(request.getCpf());
        paciente.setDataNascimento(request.getDataNascimento());
        paciente.setTelefone(request.getTelefone());
        paciente.setGenero(request.getGenero());
        paciente.setDeleted(false);

        if (request.getEndereco() != null) {
            Endereco endereco = mapToEndereco(request.getEndereco());
            endereco = enderecoRepository.save(endereco);
            paciente.setEndereco(endereco);
        }

        Paciente saved = pacienteRepository.save(paciente);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public PacienteResponseDTO getById(Long id) {
        Paciente paciente = pacienteRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente não encontrado com ID: " + id));
        return mapToResponse(paciente);
    }

    @Transactional(readOnly = true)
    public List<PacienteResponseDTO> getAll() {
        return pacienteRepository.findByDeletedFalse().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public PacienteResponseDTO update(Long id, PacienteRequestDTO request) {
        Paciente paciente = pacienteRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente não encontrado com ID: " + id));

        if (request.getNome() != null) {
            paciente.setNome(request.getNome());
        }
        if (request.getEmail() != null && !request.getEmail().equals(paciente.getEmail())) {
            if (pacienteRepository.existsByEmail(request.getEmail())) {
                throw new IllegalArgumentException("Email já cadastrado: " + request.getEmail());
            }
            paciente.setEmail(request.getEmail());
        }
        if (request.getCpf() != null && !request.getCpf().equals(paciente.getCpf())) {
            if (pacienteRepository.existsByCpf(request.getCpf())) {
                throw new IllegalArgumentException("CPF já cadastrado: " + request.getCpf());
            }
            paciente.setCpf(request.getCpf());
        }
        if (request.getDataNascimento() != null) {
            paciente.setDataNascimento(request.getDataNascimento());
        }
        if (request.getTelefone() != null) {
            paciente.setTelefone(request.getTelefone());
        }
        if (request.getGenero() != null) {
            paciente.setGenero(request.getGenero());
        }

        if (request.getEndereco() != null) {
            if (paciente.getEndereco() != null) {
                updateEndereco(paciente.getEndereco(), request.getEndereco());
            } else {
                Endereco endereco = mapToEndereco(request.getEndereco());
                endereco = enderecoRepository.save(endereco);
                paciente.setEndereco(endereco);
            }
        }

        Paciente updated = pacienteRepository.save(paciente);
        return mapToResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        Paciente paciente = pacienteRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente não encontrado com ID: " + id));
        paciente.setDeleted(true);
        pacienteRepository.save(paciente);
    }

    private PacienteResponseDTO mapToResponse(Paciente paciente) {
        PacienteResponseDTO dto = new PacienteResponseDTO();
        dto.setId(paciente.getId());
        dto.setNome(paciente.getNome());
        dto.setEmail(paciente.getEmail());
        dto.setCpf(paciente.getCpf());
        dto.setDataNascimento(paciente.getDataNascimento());
        dto.setTelefone(paciente.getTelefone());
        dto.setGenero(paciente.getGenero());

        if (paciente.getEndereco() != null) {
            dto.setEndereco(mapToEnderecoDTO(paciente.getEndereco()));
        }

        if (paciente.getProntuario() != null) {
            dto.setProntuarioId(paciente.getProntuario().getId());
        }

        return dto;
    }

    private Endereco mapToEndereco(EnderecoDTO dto) {
        Endereco endereco = new Endereco();
        endereco.setLogradouro(dto.getLogradouro());
        endereco.setNumero(dto.getNumero());
        endereco.setComplemento(dto.getComplemento());
        endereco.setBairro(dto.getBairro());
        endereco.setCidade(dto.getCidade());
        endereco.setEstado(dto.getEstado());
        endereco.setCep(dto.getCep());
        return endereco;
    }

    private EnderecoDTO mapToEnderecoDTO(Endereco endereco) {
        EnderecoDTO dto = new EnderecoDTO();
        dto.setId(endereco.getId());
        dto.setLogradouro(endereco.getLogradouro());
        dto.setNumero(endereco.getNumero());
        dto.setComplemento(endereco.getComplemento());
        dto.setBairro(endereco.getBairro());
        dto.setCidade(endereco.getCidade());
        dto.setEstado(endereco.getEstado());
        dto.setCep(endereco.getCep());
        return dto;
    }

    private void updateEndereco(Endereco endereco, EnderecoDTO dto) {
        if (dto.getLogradouro() != null) endereco.setLogradouro(dto.getLogradouro());
        if (dto.getNumero() != null) endereco.setNumero(dto.getNumero());
        if (dto.getComplemento() != null) endereco.setComplemento(dto.getComplemento());
        if (dto.getBairro() != null) endereco.setBairro(dto.getBairro());
        if (dto.getCidade() != null) endereco.setCidade(dto.getCidade());
        if (dto.getEstado() != null) endereco.setEstado(dto.getEstado());
        if (dto.getCep() != null) endereco.setCep(dto.getCep());
    }
}
