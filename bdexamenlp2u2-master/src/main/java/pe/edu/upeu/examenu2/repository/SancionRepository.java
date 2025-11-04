package pe.edu.upeu.examenu2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.examenu2.entity.Sancion;

public interface SancionRepository extends JpaRepository<Sancion, Long> {
}
