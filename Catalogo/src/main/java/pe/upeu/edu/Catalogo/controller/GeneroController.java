package pe.upeu.edu.Catalogo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.upeu.edu.Catalogo.dto.*;
import pe.upeu.edu.Catalogo.service.GeneroService;
import java.util.*;

@RestController
@RequestMapping("/generos")
@RequiredArgsConstructor
public class GeneroController {

    private final GeneroService generoService;

    @GetMapping
    public ResponseEntity<List<GeneroResponseDTO>> findAll() {
        return ResponseEntity.ok(generoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneroResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(generoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<GeneroResponseDTO> save(@Valid @RequestBody GeneroRequestDTO dto) {
        return ResponseEntity.status(201).body(generoService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneroResponseDTO> update(@PathVariable UUID id,
                                                    @Valid @RequestBody GeneroRequestDTO dto) {
        return ResponseEntity.ok(generoService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        generoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}