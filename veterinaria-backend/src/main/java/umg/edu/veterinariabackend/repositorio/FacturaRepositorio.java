package umg.edu.veterinariabackend.repositorio;

import umg.edu.veterinariabackend.entidad.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface FacturaRepositorio extends JpaRepository<Factura, Long> {

    // Buscar facturas por NIT
    List<Factura> findByNit(String nit);

    // Buscar facturas por nombre fiscal
    List<Factura> findByNombreFiscalContainingIgnoreCase(String nombreFiscal);

    // Buscar facturas por cliente
    List<Factura> findByClienteId(Long clienteId);

    // Buscar facturas por rango de fechas
    List<Factura> findByFechaBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin);

    // Buscar facturas por rango de total
    List<Factura> findByTotalBetween(BigDecimal totalMin, BigDecimal totalMax);

    // Buscar facturas con total mayor a
    List<Factura> findByTotalGreaterThanEqual(BigDecimal total);

    // Reporte: facturación total por rango de fechas
    @Query("SELECT SUM(f.total) FROM Factura f WHERE f.fecha BETWEEN :fechaInicio AND :fechaFin")
    BigDecimal sumatoriaFacturacionPorFecha(@Param("fechaInicio") LocalDateTime fechaInicio,
                                            @Param("fechaFin") LocalDateTime fechaFin);

    // Reporte: facturas con sus tratamientos (para detalles)
    @Query("SELECT f FROM Factura f LEFT JOIN FETCH f.tratamientos WHERE f.id = :facturaId")
    Optional<Factura> findFacturaConTratamientos(@Param("facturaId") Long facturaId);

    // Reporte: top 5 clientes que más gastan
    @Query("SELECT f.cliente.nombre, SUM(f.total) FROM Factura f GROUP BY f.cliente.id, f.cliente.nombre ORDER BY SUM(f.total) DESC")
    List<Object[]> findTopClientesPorGasto(@Param("limite") int limite);

    // Reporte: facturación mensual
    @Query("SELECT YEAR(f.fecha), MONTH(f.fecha), SUM(f.total) FROM Factura f GROUP BY YEAR(f.fecha), MONTH(f.fecha) ORDER BY YEAR(f.fecha) DESC, MONTH(f.fecha) DESC")
    List<Object[]> findFacturacionMensual();

    // Buscar facturas por tratamiento
    @Query("SELECT f FROM Factura f JOIN f.tratamientos t WHERE t.id = :tratamientoId")
    List<Factura> findByTratamientoId(@Param("tratamientoId") Long tratamientoId);
}
