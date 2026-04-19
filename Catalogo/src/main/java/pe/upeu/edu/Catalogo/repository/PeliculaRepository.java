package pe.upeu.edu.Catalogo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.upeu.edu.Catalogo.entity.Pelicula;
import java.util.UUID;

public interface PeliculaRepository extends JpaRepository<Pelicula, UUID> {
}