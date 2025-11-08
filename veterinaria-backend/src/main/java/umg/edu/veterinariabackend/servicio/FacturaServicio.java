package umg.edu.veterinariabackend.servicio;

import umg.edu.veterinariabackend.entidad.Factura;
import umg.edu.veterinariabackend.entidad.Cliente;
import umg.edu.veterinariabackend.entidad.Tratamiento;
import umg.edu.veterinariabackend.repositorio.FacturaRepositorio;
import umg.edu.veterinariabackend.repositorio.ClienteRepositorio;
import umg.edu.veterinariabackend.repositorio.TratamientoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

@Service
@Transactional
public class FacturaServicio {

    @Autowired
    private FacturaRepositorio facturaRepositorio;

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @Autowired
    private TratamientoRepositorio tratamientoRepositorio;

    // Crear nueva factura
    public Factura crearFactura(Factura factura, Long clienteId, List<Long> tratamientosIds) {
        Cliente cliente = clienteRepositorio.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + clienteId));

        List<Tratamiento> tratamientos = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        // Validar y calcular total de tratamientos
        for (Long tratamientoId : tratamientosIds) {
            Tratamiento tratamiento = tratamientoRepositorio.findById(tratamientoId)
                    .orElseThrow(() -> new RuntimeException("Tratamiento no encontrado con ID: " + tratamientoId));
            tratamientos.add(tratamiento);
            total = total.add(tratamiento.getCosto());
        }

        factura.setCliente(cliente);
        factura.setTratamientos(tratamientos);
        factura.setTotal(total);

        return facturaRepositorio.save(factura);
    }

    // Obtener todas las facturas
    public List<Factura> obtenerTodasFacturas() {
        return facturaRepositorio.findAll();
    }

    // Obtener factura por ID
    public Factura obtenerFacturaPorId(Long id) {
        return facturaRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada con ID: " + id));
    }

    // Obtener factura con tratamientos (para detalles)
    public Factura obtenerFacturaConTratamientos(Long id) {
        return facturaRepositorio.findFacturaConTratamientos(id)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada con ID: " + id));
    }

    // Actualizar factura
    public Factura actualizarFactura(Long id, Factura facturaActualizada) {
        Factura facturaExistente = obtenerFacturaPorId(id);

        facturaExistente.setNit(facturaActualizada.getNit());
        facturaExistente.setNombreFiscal(facturaActualizada.getNombreFiscal());
        facturaExistente.setDireccionFiscal(facturaActualizada.getDireccionFiscal());

        return facturaRepositorio.save(facturaExistente);
    }

    // Eliminar factura
    public void eliminarFactura(Long id) {
        Factura factura = obtenerFacturaPorId(id);
        facturaRepositorio.delete(factura);
    }

    // Buscar facturas por NIT
    public List<Factura> buscarFacturasPorNit(String nit) {
        return facturaRepositorio.findByNit(nit);
    }

    // Buscar facturas por nombre fiscal
    public List<Factura> buscarFacturasPorNombreFiscal(String nombreFiscal) {
        return facturaRepositorio.findByNombreFiscalContainingIgnoreCase(nombreFiscal);
    }

    // Obtener facturas por cliente
    public List<Factura> obtenerFacturasPorCliente(Long clienteId) {
        return facturaRepositorio.findByClienteId(clienteId);
    }

    // Obtener facturas por rango de fechas
    public List<Factura> obtenerFacturasPorRangoFechas(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        return facturaRepositorio.findByFechaBetween(fechaInicio, fechaFin);
    }

    // Reporte: facturación por rango de fechas
    public BigDecimal obtenerFacturacionPorFecha(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        BigDecimal facturacion = facturaRepositorio.sumatoriaFacturacionPorFecha(fechaInicio, fechaFin);
        return facturacion != null ? facturacion : BigDecimal.ZERO;
    }

    // Reporte: top clientes por gasto
    public List<Object[]> obtenerTopClientesPorGasto(int limite) {
        return facturaRepositorio.findTopClientesPorGasto(limite);
    }

    // Reporte: facturación mensual
    public List<Object[]> obtenerFacturacionMensual() {
        return facturaRepositorio.findFacturacionMensual();
    }

    // Obtener facturas por tratamiento
    public List<Factura> obtenerFacturasPorTratamiento(Long tratamientoId) {
        return facturaRepositorio.findByTratamientoId(tratamientoId);
    }
}
