package com.example.vidaplus.controller;

import com.example.vidaplus.dto.ExameRequestDTO;
import com.example.vidaplus.dto.ExameResponseDTO;
import com.example.vidaplus.service.ExameService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exames")
public class ExameController {

    private final ExameService exameService;

    public ExameController(ExameService exameService) {
        this.exameService = exameService;
    }

    @PostMapping
    public ResponseEntity<ExameResponseDTO> create(@Valid @RequestBody ExameRequestDTO request) {
        ExameResponseDTO response = exameService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExameResponseDTO> getById(@PathVariable Long id) {
        ExameResponseDTO response = exameService.getById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ExameResponseDTO>> getAll() {
        List<ExameResponseDTO> response = exameService.getAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/consulta/{consultaId}")
    public ResponseEntity<List<ExameResponseDTO>> getByConsultaId(@PathVariable Long consultaId) {
        List<ExameResponseDTO> response = exameService.getByConsultaId(consultaId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExameResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ExameRequestDTO request) {
        ExameResponseDTO response = exameService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        exameService.delete(id);
        return ResponseEntity.noContent().build();
    }
}






