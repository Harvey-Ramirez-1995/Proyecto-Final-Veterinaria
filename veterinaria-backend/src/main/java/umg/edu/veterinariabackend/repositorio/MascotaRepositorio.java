package umg.edu.veterinariabackend.repositorio;

import umg.edu.veterinariabackend.entidad.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface MascotaRepositorio extends JpaRepository<Mascota, Long> {

    // Buscar mascotas por nombre
    List<Mascota> findByNombreContainingIgnoreCase(String nombre);

    // Buscar mascotas por especie
    List<Mascota> findByEspecie(String especie);

    // Buscar mascotas por raza
    List<Mascota> findByRazaContainingIgnoreCase(String raza);

    // Buscar mascotas de un cliente específico
    List<Mascota> findByClienteId(Long clienteId);

    // Buscar mascotas por especie y raza
    List<Mascota> findByEspecieAndRaza(String especie, String raza);

    // Historial médico de una mascota (con citas y tratamientos)
    @Query("SELECT m FROM Mascota m LEFT JOIN FETCH m.citas c LEFT JOIN FETCH c.tratamiento WHERE m.id = :mascotaId")
    Optional<Mascota> findMascotaConHistorial(@Param("mascotaId") Long mascotaId);

    // Contar mascotas por especie (para reporte)
    @Query("SELECT m.especie, COUNT(m) FROM Mascota m GROUP BY m.especie")
    List<Object[]> contarMascotasPorEspecie();

    // Buscar mascotas por cliente email
    @Query("SELECT m FROM Mascota m WHERE m.cliente.email = :email")
    List<Mascota> findByClienteEmail(@Param("email") String email);
}
