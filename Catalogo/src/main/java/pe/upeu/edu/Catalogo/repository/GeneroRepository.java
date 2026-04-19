package pe.upeu.edu.Catalogo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.upeu.edu.Catalogo.entity.Genero;
import java.util.UUID;

public interface GeneroRepository extends JpaRepository<Genero, UUID> {
}