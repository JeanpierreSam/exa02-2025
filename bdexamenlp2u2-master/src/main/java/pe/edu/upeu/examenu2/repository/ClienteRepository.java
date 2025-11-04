package pe.edu.upeu.examenu2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.examenu2.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByEmail(String email);
    boolean existsByTelefono(String telefono);
    boolean existsByDni(String dni);

    boolean existsByEmailAndIdClienteNot(String email, Long id);
    boolean existsByTelefonoAndIdClienteNot(String telefono, Long id);
    boolean existsByDniAndIdClienteNot(String dni, Long id);
}
