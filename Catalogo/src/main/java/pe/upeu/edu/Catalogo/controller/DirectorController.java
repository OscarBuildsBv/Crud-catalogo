package pe.upeu.edu.Catalogo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.upeu.edu.Catalogo.dto.*;
import pe.upeu.edu.Catalogo.service.DirectorService;
import java.util.*;

@RestController
@RequestMapping("/directores")
@RequiredArgsConstructor
public class DirectorController {

    private final DirectorService directorService;

    @GetMapping
    public ResponseEntity<List<DirectorResponseDTO>> findAll() {
        return ResponseEntity.ok(directorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DirectorResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(directorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<DirectorResponseDTO> save(@Valid @RequestBody DirectorRequestDTO dto) {
        return ResponseEntity.status(201).body(directorService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DirectorResponseDTO> update(@PathVariable UUID id,
                                                      @Valid @RequestBody DirectorRequestDTO dto) {
        return ResponseEntity.ok(directorService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        directorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}