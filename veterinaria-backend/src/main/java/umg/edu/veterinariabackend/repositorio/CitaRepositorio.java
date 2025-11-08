package umg.edu.veterinariabackend.repositorio;

import umg.edu.veterinariabackend.entidad.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface CitaRepositorio extends JpaRepository<Cita, Long> {

    // Buscar citas por fecha
    List<Cita> findByFecha(LocalDate fecha);

    // Buscar citas por estado
    List<Cita> findByEstado(String estado);

    // Buscar citas por veterinario
    List<Cita> findByVeterinarioContainingIgnoreCase(String veterinario);

    // Buscar citas de una mascota específica
    List<Cita> findByMascotaId(Long mascotaId);

    // Buscar citas por rango de fechas
    List<Cita> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);

    // Buscar citas pendientes (PROGRAMADA) para hoy
    @Query("SELECT c FROM Cita c WHERE c.fecha = :fecha AND c.estado = 'PROGRAMADA'")
    List<Cita> findCitasPendientesHoy(@Param("fecha") LocalDate fecha);

    // Buscar citas con tratamiento (para facturación)
    @Query("SELECT c FROM Cita c WHERE c.tratamiento IS NOT NULL")
    List<Cita> findCitasConTratamiento();

    // Reporte: citas por estado
    @Query("SELECT c.estado, COUNT(c) FROM Cita c GROUP BY c.estado")
    List<Object[]> contarCitasPorEstado();

    // Buscar citas por cliente
    @Query("SELECT c FROM Cita c WHERE c.mascota.cliente.id = :clienteId")
    List<Cita> findByClienteId(@Param("clienteId") Long clienteId);
}