package umg.edu.veterinariabackend.controlador;

import umg.edu.veterinariabackend.entidad.Factura;
import umg.edu.veterinariabackend.servicio.FacturaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/facturas")
public class FacturaControlador {

    @Autowired
    private FacturaServicio facturaServicio;

    // GET /api/v1/facturas - Obtener todas las facturas
    @GetMapping
    public List<Factura> obtenerTodasFacturas() {
        return facturaServicio.obtenerTodasFacturas();
    }

    // GET /api/v1/facturas/{id} - Obtener factura por ID
    @GetMapping("/{id}")
    public ResponseEntity<Factura> obtenerFacturaPorId(@PathVariable Long id) {
        try {
            Factura factura = facturaServicio.obtenerFacturaPorId(id);
            return ResponseEntity.ok(factura);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/v1/facturas/{id}/detalle - Obtener factura con tratamientos (detalle completo)
    @GetMapping("/{id}/detalle")
    public ResponseEntity<Factura> obtenerFacturaConTratamientos(@PathVariable Long id) {
        try {
            Factura factura = facturaServicio.obtenerFacturaConTratamientos(id);
            return ResponseEntity.ok(factura);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /api/v1/facturas - Crear nueva factura (con clienteId y tratamientosIds)
    @PostMapping
    public ResponseEntity<?> crearFactura(@Valid @RequestBody Factura factura,
                                          @RequestParam Long clienteId,
                                          @RequestParam List<Long> tratamientosIds) {
        try {
            Factura nuevaFactura = facturaServicio.crearFactura(factura, clienteId, tratamientosIds);
            return ResponseEntity.ok(nuevaFactura);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT /api/v1/facturas/{id} - Actualizar factura
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarFactura(@PathVariable Long id, @Valid @RequestBody Factura factura) {
        try {
            Factura facturaActualizada = facturaServicio.actualizarFactura(id, factura);
            return ResponseEntity.ok(facturaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE /api/v1/facturas/{id} - Eliminar factura
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarFactura(@PathVariable Long id) {
        try {
            facturaServicio.eliminarFactura(id);
            return ResponseEntity.ok().body("Factura eliminada correctamente");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/v1/facturas/buscar-nit - Buscar facturas por NIT
    @GetMapping("/buscar-nit")
    public List<Factura> buscarFacturasPorNit(@RequestParam String nit) {
        return facturaServicio.buscarFacturasPorNit(nit);
    }

    // GET /api/v1/facturas/buscar-nombre - Buscar facturas por nombre fiscal
    @GetMapping("/buscar-nombre")
    public List<Factura> buscarFacturasPorNombreFiscal(@RequestParam String nombreFiscal) {
        return facturaServicio.buscarFacturasPorNombreFiscal(nombreFiscal);
    }

    // GET /api/v1/facturas/cliente/{clienteId} - Obtener facturas por cliente
    @GetMapping("/cliente/{clienteId}")
    public List<Factura> obtenerFacturasPorCliente(@PathVariable Long clienteId) {
        return facturaServicio.obtenerFacturasPorCliente(clienteId);
    }

    // GET /api/v1/facturas/rango-fechas - Obtener facturas por rango de fechas
    @GetMapping("/rango-fechas")
    public List<Factura> obtenerFacturasPorRangoFechas(@RequestParam String fechaInicio, @RequestParam String fechaFin) {
        LocalDateTime inicio = LocalDateTime.parse(fechaInicio);
        LocalDateTime fin = LocalDateTime.parse(fechaFin);
        return facturaServicio.obtenerFacturasPorRangoFechas(inicio, fin);
    }

    // GET /api/v1/facturas/reporte/facturacion-fechas - REPORTE 2: Facturación por rango de fechas
    @GetMapping("/reporte/facturacion-fechas")
    public ResponseEntity<BigDecimal> obtenerFacturacionPorFecha(@RequestParam String fechaInicio, @RequestParam String fechaFin) {
        LocalDateTime inicio = LocalDate.parse(fechaInicio).atStartOfDay();
        LocalDateTime fin = LocalDate.parse(fechaFin).atTime(23, 59, 59);
        BigDecimal facturacion = facturaServicio.obtenerFacturacionPorFecha(inicio, fin);
        return ResponseEntity.ok(facturacion);
    }

    // GET /api/v1/facturas/reporte/top-clientes - Reporte: top clientes por gasto
    @GetMapping("/reporte/top-clientes")
    public List<Object[]> obtenerTopClientesPorGasto(@RequestParam(defaultValue = "5") int limite) {
        return facturaServicio.obtenerTopClientesPorGasto(limite);
    }

    // GET /api/v1/facturas/reporte/facturacion-mensual - Reporte: facturación mensual
    @GetMapping("/reporte/facturacion-mensual")
    public List<Object[]> obtenerFacturacionMensual() {
        return facturaServicio.obtenerFacturacionMensual();
    }

    // GET /api/v1/facturas/tratamiento/{tratamientoId} - Obtener facturas por tratamiento
    @GetMapping("/tratamiento/{tratamientoId}")
    public List<Factura> obtenerFacturasPorTratamiento(@PathVariable Long tratamientoId) {
        return facturaServicio.obtenerFacturasPorTratamiento(tratamientoId);
    }
}