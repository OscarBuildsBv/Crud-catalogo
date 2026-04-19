package pe.upeu.edu.Catalogo.mapper;

import org.springframework.stereotype.Component;
import pe.upeu.edu.Catalogo.dto.*;
import pe.upeu.edu.Catalogo.entity.*;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class PeliculaMapper {

    public PeliculaResponseDTO toDTO(Pelicula p) {
        List<String> generos = p.getPeliculaGeneros() == null ? List.of() :
                p.getPeliculaGeneros().stream()
                .map(pg -> pg.getGenero().getNombre())
                .collect(Collectors.toList());

        return new PeliculaResponseDTO(
                p.getId(),
                p.getTitulo(),
                p.getSinopsis(),
                p.getAnyoEstreno(),
                p.getDuracionMinutos(),
                p.getClasificacion(),
                p.getDirector().getNombre(),
                generos
        );
    }
}