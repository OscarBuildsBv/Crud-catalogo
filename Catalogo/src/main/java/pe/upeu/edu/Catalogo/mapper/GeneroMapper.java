package pe.upeu.edu.Catalogo.mapper;

import org.springframework.stereotype.Component;
import pe.upeu.edu.Catalogo.dto.*;
import pe.upeu.edu.Catalogo.entity.Genero;

@Component
public class GeneroMapper {

    public Genero toEntity(GeneroRequestDTO dto) {
        return Genero.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .build();
    }

    public GeneroResponseDTO toDTO(Genero entity) {
        return new GeneroResponseDTO(
                entity.getId(),
                entity.getNombre(),
                entity.getDescripcion()
        );
    }
}