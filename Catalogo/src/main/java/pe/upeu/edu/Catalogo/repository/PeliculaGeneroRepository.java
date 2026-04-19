package pe.upeu.edu.Catalogo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.upeu.edu.Catalogo.entity.PeliculaGenero;
import java.util.UUID;

public interface PeliculaGeneroRepository extends JpaRepository<PeliculaGenero, UUID> {
}