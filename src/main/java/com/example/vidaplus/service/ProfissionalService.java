package com.example.vidaplus.service;

import com.example.vidaplus.domain.Endereco;
import com.example.vidaplus.domain.Profissional;
import com.example.vidaplus.dto.*;
import com.example.vidaplus.exceptions.ResourceNotFoundException;
import com.example.vidaplus.repository.EnderecoRepository;
import com.example.vidaplus.repository.ProfissionalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfissionalService {

    private final ProfissionalRepository profissionalRepository;
    private final EnderecoRepository enderecoRepository;

    public ProfissionalService(ProfissionalRepository profissionalRepository, EnderecoRepository enderecoRepository) {
        this.profissionalRepository = profissionalRepository;
        this.enderecoRepository = enderecoRepository;
    }

    @Transactional
    public ProfissionalResponseDTO create(ProfissionalRequestDTO request) {
        if (profissionalRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado: " + request.getEmail());
        }
        if (request.getCrm() != null && profissionalRepository.existsByCrm(request.getCrm())) {
            throw new IllegalArgumentException("CRM já cadastrado: " + request.getCrm());
        }

        Profissional profissional = new Profissional();
        profissional.setNome(request.getNome());
        profissional.setEmail(request.getEmail());
        profissional.setTelefone(request.getTelefone());
        profissional.setCrm(request.getCrm());
        profissional.setEspecialidade(request.getEspecialidade());
        profissional.setTipo(request.getTipo());

        if (request.getEndereco() != null) {
            Endereco endereco = mapToEndereco(request.getEndereco());
            endereco = enderecoRepository.save(endereco);
            profissional.setEndereco(endereco);
        }

        Profissional saved = profissionalRepository.save(profissional);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public ProfissionalResponseDTO getById(Long id) {
        Profissional profissional = profissionalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profissional não encontrado com ID: " + id));
        return mapToResponse(profissional);
    }

    @Transactional(readOnly = true)
    public List<ProfissionalResponseDTO> getAll() {
        return profissionalRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public ProfissionalResponseDTO update(Long id, ProfissionalRequestDTO request) {
        Profissional profissional = profissionalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profissional não encontrado com ID: " + id));

        if (request.getNome() != null) {
            profissional.setNome(request.getNome());
        }
        if (request.getEmail() != null && !request.getEmail().equals(profissional.getEmail())) {
            if (profissionalRepository.existsByEmail(request.getEmail())) {
                throw new IllegalArgumentException("Email já cadastrado: " + request.getEmail());
            }
            profissional.setEmail(request.getEmail());
        }
        if (request.getTelefone() != null) {
            profissional.setTelefone(request.getTelefone());
        }
        if (request.getCrm() != null && !request.getCrm().equals(profissional.getCrm())) {
            if (profissionalRepository.existsByCrm(request.getCrm())) {
                throw new IllegalArgumentException("CRM já cadastrado: " + request.getCrm());
            }
            profissional.setCrm(request.getCrm());
        }
        if (request.getEspecialidade() != null) {
            profissional.setEspecialidade(request.getEspecialidade());
        }
        if (request.getTipo() != null) {
            profissional.setTipo(request.getTipo());
        }

        if (request.getEndereco() != null) {
            if (profissional.getEndereco() != null) {
                updateEndereco(profissional.getEndereco(), request.getEndereco());
            } else {
                Endereco endereco = mapToEndereco(request.getEndereco());
                endereco = enderecoRepository.save(endereco);
                profissional.setEndereco(endereco);
            }
        }

        Profissional updated = profissionalRepository.save(profissional);
        return mapToResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!profissionalRepository.existsById(id)) {
            throw new ResourceNotFoundException("Profissional não encontrado com ID: " + id);
        }
        profissionalRepository.deleteById(id);
    }

    private ProfissionalResponseDTO mapToResponse(Profissional profissional) {
        ProfissionalResponseDTO dto = new ProfissionalResponseDTO();
        dto.setId(profissional.getId());
        dto.setNome(profissional.getNome());
        dto.setEmail(profissional.getEmail());
        dto.setTelefone(profissional.getTelefone());
        dto.setCrm(profissional.getCrm());
        dto.setEspecialidade(profissional.getEspecialidade());
        dto.setTipo(profissional.getTipo());

        if (profissional.getEndereco() != null) {
            dto.setEndereco(mapToEnderecoDTO(profissional.getEndereco()));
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






