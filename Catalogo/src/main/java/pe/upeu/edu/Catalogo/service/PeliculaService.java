package pe.upeu.edu.Catalogo.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.upeu.edu.Catalogo.dto.*;
import pe.upeu.edu.Catalogo.entity.*;
import pe.upeu.edu.Catalogo.mapper.PeliculaMapper;
import pe.upeu.edu.Catalogo.repository.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class PeliculaService {

    private final PeliculaRepository peliculaRepository;
    private final DirectorRepository directorRepository;
    private final GeneroRepository generoRepository;
    private final PeliculaGeneroRepository peliculaGeneroRepository;
    private final PeliculaMapper peliculaMapper;

    public List<PeliculaResponseDTO> findAll() {
        return peliculaRepository.findAll()
                .stream()
                .map(peliculaMapper::toDTO)
                .collect(Collectors.toList());
    }

    public PeliculaResponseDTO findById(UUID id) {
        return peliculaMapper.toDTO(
                peliculaRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Pelicula no encontrada: " + id))
        );
    }

    public PeliculaResponseDTO save(PeliculaRequestDTO dto) {
        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new RuntimeException("Director no encontrado: " + dto.getDirectorId()));
        Pelicula pelicula = Pelicula.builder()
                .titulo(dto.getTitulo())
                .sinopsis(dto.getSinopsis())
                .anyoEstreno(dto.getAnyoEstreno())
                .duracionMinutos(dto.getDuracionMinutos())
                .clasificacion(dto.getClasificacion())
                .director(director)
                .build();
        return peliculaMapper.toDTO(peliculaRepository.save(pelicula));
    }

    public PeliculaResponseDTO update(UUID id, PeliculaRequestDTO dto) {
        Pelicula pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pelicula no encontrada: " + id));
        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new RuntimeException("Director no encontrado: " + dto.getDirectorId()));
        pelicula.setTitulo(dto.getTitulo());
        pelicula.setSinopsis(dto.getSinopsis());
        pelicula.setAnyoEstreno(dto.getAnyoEstreno());
        pelicula.setDuracionMinutos(dto.getDuracionMinutos());
        pelicula.setClasificacion(dto.getClasificacion());
        pelicula.setDirector(director);
        return peliculaMapper.toDTO(peliculaRepository.save(pelicula));
    }

    public void delete(UUID id) {
        peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pelicula no encontrada: " + id));
        peliculaRepository.deleteById(id);
    }

    // ★ Endpoint estrella — Parte E
    public PeliculaResponseDTO saveConGeneros(PeliculaConGenerosRequestDTO dto) {
        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new RuntimeException("Director no encontrado"));

        Pelicula pelicula = Pelicula.builder()
                .titulo(dto.getTitulo())
                .sinopsis(dto.getSinopsis())
                .anyoEstreno(dto.getAnyoEstreno())
                .duracionMinutos(dto.getDuracionMinutos())
                .clasificacion(dto.getClasificacion())
                .director(director)
                .build();
        pelicula = peliculaRepository.save(pelicula);

        for (UUID generoId : dto.getGeneroIds()) {
            Genero genero = generoRepository.findById(generoId)
                    .orElseThrow(() -> new RuntimeException("Genero no encontrado: " + generoId));
            PeliculaGenero pg = PeliculaGenero.builder()
                    .pelicula(pelicula)
                    .genero(genero)
                    .build();
            peliculaGeneroRepository.save(pg);
        }

        return peliculaMapper.toDTO(
                peliculaRepository.findById(pelicula.getId()).get()
        );
    }
}