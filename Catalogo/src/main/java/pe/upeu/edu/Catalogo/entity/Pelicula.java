package pe.upeu.edu.Catalogo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "peliculas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 200)
    private String titulo;

    @Column(length = 1000)
    private String sinopsis;

    @Column(nullable = false)
    private Integer anyoEstreno;

    @Column(nullable = false)
    private Integer duracionMinutos;

    @Column(length = 10)
    private String clasificacion;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "director_id", nullable = false)
    private Director director;

    @OneToMany(mappedBy = "pelicula",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true)
    private List<PeliculaGenero> peliculaGeneros = new ArrayList<>();
}