package pe.upeu.edu.Catalogo.dto;

import lombok.*;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaResponseDTO {

    private UUID id;
    private String titulo;
    private String sinopsis;
    private Integer anyoEstreno;
    private Integer duracionMinutos;
    private String clasificacion;
    private String nombreDirector;       // nombre del director
    private List<String> generos;        // lista de nombres de géneros
}