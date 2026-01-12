package com.example.vidaplus.controller;

import com.example.vidaplus.dto.ConsultaRequestDTO;
import com.example.vidaplus.dto.ConsultaResponseDTO;
import com.example.vidaplus.service.ConsultaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @PostMapping
    public ResponseEntity<ConsultaResponseDTO> create(@Valid @RequestBody ConsultaRequestDTO request) {
        ConsultaResponseDTO response = consultaService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConsultaResponseDTO> getById(@PathVariable Long id) {
        ConsultaResponseDTO response = consultaService.getById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ConsultaResponseDTO>> getAll() {
        List<ConsultaResponseDTO> response = consultaService.getAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<ConsultaResponseDTO>> getByPacienteId(@PathVariable Long pacienteId) {
        List<ConsultaResponseDTO> response = consultaService.getByPacienteId(pacienteId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/profissional/{profissionalId}")
    public ResponseEntity<List<ConsultaResponseDTO>> getByProfissionalId(@PathVariable Long profissionalId) {
        List<ConsultaResponseDTO> response = consultaService.getByProfissionalId(profissionalId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConsultaResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ConsultaRequestDTO request) {
        ConsultaResponseDTO response = consultaService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        consultaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}






