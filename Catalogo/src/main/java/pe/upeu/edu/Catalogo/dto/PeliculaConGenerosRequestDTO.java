package pe.upeu.edu.Catalogo.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaConGenerosRequestDTO {

    @NotBlank @Size(max = 200)
    private String titulo;

    @Size(max = 1000)
    private String sinopsis;

    @NotNull
    private Integer anyoEstreno;

    @NotNull @Min(1)
    private Integer duracionMinutos;

    @Size(max = 10)
    private String clasificacion;

    @NotNull
    private UUID directorId;

    @NotEmpty   // mínimo 1 elemento
    private List<UUID> generoIds;
}