package pe.upeu.edu.Catalogo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.upeu.edu.Catalogo.entity.Director;
import java.util.UUID;

public interface DirectorRepository extends JpaRepository<Director, UUID> {
}