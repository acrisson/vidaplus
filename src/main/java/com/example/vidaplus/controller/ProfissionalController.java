package com.example.vidaplus.controller;

import com.example.vidaplus.dto.ProfissionalRequestDTO;
import com.example.vidaplus.dto.ProfissionalResponseDTO;
import com.example.vidaplus.service.ProfissionalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profissionais")
public class ProfissionalController {

    private final ProfissionalService profissionalService;

    public ProfissionalController(ProfissionalService profissionalService) {
        this.profissionalService = profissionalService;
    }

    @PostMapping
    public ResponseEntity<ProfissionalResponseDTO> create(@Valid @RequestBody ProfissionalRequestDTO request) {
        ProfissionalResponseDTO response = profissionalService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfissionalResponseDTO> getById(@PathVariable Long id) {
        ProfissionalResponseDTO response = profissionalService.getById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ProfissionalResponseDTO>> getAll() {
        List<ProfissionalResponseDTO> response = profissionalService.getAll();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfissionalResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ProfissionalRequestDTO request) {
        ProfissionalResponseDTO response = profissionalService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        profissionalService.delete(id);
        return ResponseEntity.noContent().build();
    }
}






