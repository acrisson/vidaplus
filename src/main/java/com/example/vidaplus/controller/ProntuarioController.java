package com.example.vidaplus.controller;

import com.example.vidaplus.dto.ProntuarioRequestDTO;
import com.example.vidaplus.dto.ProntuarioResponseDTO;
import com.example.vidaplus.service.ProntuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prontuarios")
public class ProntuarioController {

    private final ProntuarioService prontuarioService;

    public ProntuarioController(ProntuarioService prontuarioService) {
        this.prontuarioService = prontuarioService;
    }

    @PostMapping
    public ResponseEntity<ProntuarioResponseDTO> create(@Valid @RequestBody ProntuarioRequestDTO request) {
        ProntuarioResponseDTO response = prontuarioService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProntuarioResponseDTO> getById(@PathVariable Long id) {
        ProntuarioResponseDTO response = prontuarioService.getById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<ProntuarioResponseDTO> getByPacienteId(@PathVariable Long pacienteId) {
        ProntuarioResponseDTO response = prontuarioService.getByPacienteId(pacienteId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ProntuarioResponseDTO>> getAll() {
        List<ProntuarioResponseDTO> response = prontuarioService.getAll();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProntuarioResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ProntuarioRequestDTO request) {
        ProntuarioResponseDTO response = prontuarioService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        prontuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}






