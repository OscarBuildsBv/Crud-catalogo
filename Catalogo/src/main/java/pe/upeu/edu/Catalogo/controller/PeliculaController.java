package pe.upeu.edu.Catalogo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.upeu.edu.Catalogo.dto.*;
import pe.upeu.edu.Catalogo.service.PeliculaService;
import java.util.*;

@RestController
@RequestMapping("/peliculas")
@RequiredArgsConstructor
public class PeliculaController {

    private final PeliculaService peliculaService;

    @GetMapping
    public ResponseEntity<List<PeliculaResponseDTO>> findAll() {
        return ResponseEntity.ok(peliculaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(peliculaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PeliculaResponseDTO> save(@Valid @RequestBody PeliculaRequestDTO dto) {
        return ResponseEntity.status(201).body(peliculaService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> update(@PathVariable UUID id,
                                                      @Valid @RequestBody PeliculaRequestDTO dto) {
        return ResponseEntity.ok(peliculaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        peliculaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ★ Endpoint estrella — Parte E
    @PostMapping("/con-generos")
    public ResponseEntity<PeliculaResponseDTO> saveConGeneros(
            @Valid @RequestBody PeliculaConGenerosRequestDTO dto) {
        return ResponseEntity.status(201).body(peliculaService.saveConGeneros(dto));
    }
}