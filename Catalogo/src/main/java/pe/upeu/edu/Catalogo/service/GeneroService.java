package pe.upeu.edu.Catalogo.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.upeu.edu.Catalogo.dto.*;
import pe.upeu.edu.Catalogo.entity.Genero;
import pe.upeu.edu.Catalogo.mapper.GeneroMapper;
import pe.upeu.edu.Catalogo.repository.GeneroRepository;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class GeneroService {

    private final GeneroRepository generoRepository;
    private final GeneroMapper generoMapper;

    public List<GeneroResponseDTO> findAll() {
        return generoRepository.findAll()
                .stream()
                .map(generoMapper::toDTO)
                .collect(Collectors.toList());
    }

    public GeneroResponseDTO findById(UUID id) {
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Genero no encontrado: " + id));
        return generoMapper.toDTO(genero);
    }

    public GeneroResponseDTO save(GeneroRequestDTO dto) {
        Genero genero = generoMapper.toEntity(dto);
        return generoMapper.toDTO(generoRepository.save(genero));
    }

    public GeneroResponseDTO update(UUID id, GeneroRequestDTO dto) {
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Genero no encontrado: " + id));
        genero.setNombre(dto.getNombre());
        genero.setDescripcion(dto.getDescripcion());
        return generoMapper.toDTO(generoRepository.save(genero));
    }

    public void delete(UUID id) {
        generoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Genero no encontrado: " + id));
        generoRepository.deleteById(id);
    }
}