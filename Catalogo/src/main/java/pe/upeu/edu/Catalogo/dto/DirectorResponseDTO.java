package pe.upeu.edu.Catalogo.dto;

import lombok.*;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DirectorResponseDTO {

    private UUID id;
    private String nombre;
    private String nacionalidad;
    private Integer anyoNacimiento;
}