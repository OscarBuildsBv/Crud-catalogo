package pe.upeu.edu.Catalogo.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.upeu.edu.Catalogo.dto.*;
import pe.upeu.edu.Catalogo.entity.Director;
import pe.upeu.edu.Catalogo.mapper.DirectorMapper;
import pe.upeu.edu.Catalogo.repository.DirectorRepository;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class DirectorService {

    private final DirectorRepository directorRepository;
    private final DirectorMapper directorMapper;

    public List<DirectorResponseDTO> findAll() {
        return directorRepository.findAll()
                .stream()
                .map(directorMapper::toDTO)
                .collect(Collectors.toList());
    }

    public DirectorResponseDTO findById(UUID id) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Director no encontrado: " + id));
        return directorMapper.toDTO(director);
    }

    public DirectorResponseDTO save(DirectorRequestDTO dto) {
        Director director = directorMapper.toEntity(dto);
        return directorMapper.toDTO(directorRepository.save(director));
    }

    public DirectorResponseDTO update(UUID id, DirectorRequestDTO dto) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Director no encontrado: " + id));
        director.setNombre(dto.getNombre());
        director.setNacionalidad(dto.getNacionalidad());
        director.setAnyoNacimiento(dto.getAnyoNacimiento());
        return directorMapper.toDTO(directorRepository.save(director));
    }

    public void delete(UUID id) {
        directorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Director no encontrado: " + id));
        directorRepository.deleteById(id);
    }
}
