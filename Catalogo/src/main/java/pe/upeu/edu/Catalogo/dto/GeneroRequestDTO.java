package pe.upeu.edu.Catalogo.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneroRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String nombre;

    @Size(max = 300)
    private String descripcion;
}