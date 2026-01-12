package com.example.vidaplus.controller;

import com.example.vidaplus.dto.TelemedicinaRequestDTO;
import com.example.vidaplus.dto.TelemedicinaResponseDTO;
import com.example.vidaplus.service.TelemedicinaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/telemedicina")
public class TelemedicinaController {

    private final TelemedicinaService telemedicinaService;

    public TelemedicinaController(TelemedicinaService telemedicinaService) {
        this.telemedicinaService = telemedicinaService;
    }

    @PostMapping
    public ResponseEntity<TelemedicinaResponseDTO> create(@Valid @RequestBody TelemedicinaRequestDTO request) {
        TelemedicinaResponseDTO response = telemedicinaService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TelemedicinaResponseDTO> getById(@PathVariable Long id) {
        TelemedicinaResponseDTO response = telemedicinaService.getById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<TelemedicinaResponseDTO>> getAll() {
        List<TelemedicinaResponseDTO> response = telemedicinaService.getAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<TelemedicinaResponseDTO>> getByPacienteId(@PathVariable Long pacienteId) {
        List<TelemedicinaResponseDTO> response = telemedicinaService.getByPacienteId(pacienteId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/profissional/{profissionalId}")
    public ResponseEntity<List<TelemedicinaResponseDTO>> getByProfissionalId(@PathVariable Long profissionalId) {
        List<TelemedicinaResponseDTO> response = telemedicinaService.getByProfissionalId(profissionalId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TelemedicinaResponseDTO> update(@PathVariable Long id, @Valid @RequestBody TelemedicinaRequestDTO request) {
        TelemedicinaResponseDTO response = telemedicinaService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        telemedicinaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}






