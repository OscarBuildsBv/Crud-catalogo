package pe.upeu.edu.Catalogo.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DirectorRequestDTO {

    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Size(max = 100)
    private String nacionalidad;

    private Integer anyoNacimiento;
}