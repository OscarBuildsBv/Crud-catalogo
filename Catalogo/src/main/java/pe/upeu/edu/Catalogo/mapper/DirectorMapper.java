package pe.upeu.edu.Catalogo.mapper;

import org.springframework.stereotype.Component;
import pe.upeu.edu.Catalogo.dto.*;
import pe.upeu.edu.Catalogo.entity.Director;

@Component
public class DirectorMapper {

    public Director toEntity(DirectorRequestDTO dto) {
        return Director.builder()
                .nombre(dto.getNombre())
                .nacionalidad(dto.getNacionalidad())
                .anyoNacimiento(dto.getAnyoNacimiento())
                .build();
    }

    public DirectorResponseDTO toDTO(Director entity) {
        return new DirectorResponseDTO(
                entity.getId(),
                entity.getNombre(),
                entity.getNacionalidad(),
                entity.getAnyoNacimiento()
        );
    }
}