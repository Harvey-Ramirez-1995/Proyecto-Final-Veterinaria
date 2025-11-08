package umg.edu.veterinariabackend.repositorio;

import umg.edu.veterinariabackend.entidad.Tratamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface TratamientoRepositorio extends JpaRepository<Tratamiento, Long> {

    // Buscar tratamientos por descripción
    List<Tratamiento> findByDescripcionContainingIgnoreCase(String descripcion);

    // Buscar tratamientos por medicamentos
    List<Tratamiento> findByMedicamentosContainingIgnoreCase(String medicamentos);

    // Buscar tratamientos por rango de costo
    List<Tratamiento> findByCostoBetween(BigDecimal costoMin, BigDecimal costoMax);

    // Buscar tratamientos por costo mayor a
    List<Tratamiento> findByCostoGreaterThanEqual(BigDecimal costo);

    // Buscar tratamientos de una cita específica
    Tratamiento findByCitaId(Long citaId);

    // Buscar tratamientos sin facturar
    @Query("SELECT t FROM Tratamiento t WHERE t.facturas IS EMPTY")
    List<Tratamiento> findTratamientosSinFacturar();

    // Reporte: costo total de tratamientos
    @Query("SELECT SUM(t.costo) FROM Tratamiento t")
    BigDecimal sumatoriaCostosTratamientos();

    // Reporte: promedio de costo por tratamiento
    @Query("SELECT AVG(t.costo) FROM Tratamiento t")
    Double promedioCostoTratamientos();

    // Buscar tratamientos por mascota
    @Query("SELECT t FROM Tratamiento t WHERE t.cita.mascota.id = :mascotaId")
    List<Tratamiento> findByMascotaId(@Param("mascotaId") Long mascotaId);

    // Buscar tratamientos por cliente
    @Query("SELECT t FROM Tratamiento t WHERE t.cita.mascota.cliente.id = :clienteId")
    List<Tratamiento> findByClienteId(@Param("clienteId") Long clienteId);
}
