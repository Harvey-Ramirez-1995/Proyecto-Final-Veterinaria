package umg.edu.veterinariabackend.repositorio;

import umg.edu.veterinariabackend.entidad.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {

    // Buscar cliente por email (debe ser único)
    Optional<Cliente> findByEmail(String email);

    // Buscar clientes por nombre (contiene)
    List<Cliente> findByNombreContainingIgnoreCase(String nombre);

    // Buscar clientes por teléfono
    List<Cliente> findByTelefono(String telefono);

    // Buscar clientes con mascotas (JOIN)
    @Query("SELECT c FROM Cliente c JOIN c.mascotas m WHERE m IS NOT NULL")
    List<Cliente> findClientesConMascotas();

    // Contar total de clientes
    @Query("SELECT COUNT(c) FROM Cliente c")
    long contarTotalClientes();

    // Buscar por nombre y teléfono
    List<Cliente> findByNombreAndTelefono(String nombre, String telefono);
}
