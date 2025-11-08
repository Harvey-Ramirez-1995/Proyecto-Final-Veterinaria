package umg.edu.veterinariabackend.controlador;

import umg.edu.veterinariabackend.entidad.Cita;
import umg.edu.veterinariabackend.servicio.CitaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/citas")
public class CitaControlador {

    @Autowired
    private CitaServicio citaServicio;

    // GET /api/v1/citas - Obtener todas las citas
    @GetMapping
    public List<Cita> obtenerTodasCitas() {
        return citaServicio.obtenerTodasCitas();
    }

    // GET /api/v1/citas/{id} - Obtener cita por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cita> obtenerCitaPorId(@PathVariable Long id) {
        try {
            Cita cita = citaServicio.obtenerCitaPorId(id);
            return ResponseEntity.ok(cita);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /api/v1/citas - Crear nueva cita (con mascotaId)
    @PostMapping
    public ResponseEntity<?> crearCita(@Valid @RequestBody Cita cita, @RequestParam Long mascotaId) {
        try {
            Cita nuevaCita = citaServicio.crearCita(cita, mascotaId);
            return ResponseEntity.ok(nuevaCita);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT /api/v1/citas/{id} - Actualizar cita
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCita(@PathVariable Long id, @Valid @RequestBody Cita cita) {
        try {
            Cita citaActualizada = citaServicio.actualizarCita(id, cita);
            return ResponseEntity.ok(citaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE /api/v1/citas/{id} - Eliminar cita
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCita(@PathVariable Long id) {
        try {
            citaServicio.eliminarCita(id);
            return ResponseEntity.ok().body("Cita eliminada correctamente");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // PATCH /api/v1/citas/{id}/estado - Cambiar estado de cita
    @PatchMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstadoCita(@PathVariable Long id, @RequestParam String nuevoEstado) {
        try {
            Cita citaActualizada = citaServicio.cambiarEstadoCita(id, nuevoEstado);
            return ResponseEntity.ok(citaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET /api/v1/citas/fecha/{fecha} - Obtener citas por fecha
    @GetMapping("/fecha/{fecha}")
    public List<Cita> obtenerCitasPorFecha(@PathVariable String fecha) {
        LocalDate fechaLocal = LocalDate.parse(fecha);
        return citaServicio.obtenerCitasPorFecha(fechaLocal);
    }

    // GET /api/v1/citas/estado/{estado} - Obtener citas por estado
    @GetMapping("/estado/{estado}")
    public List<Cita> obtenerCitasPorEstado(@PathVariable String estado) {
        return citaServicio.obtenerCitasPorEstado(estado);
    }

    // GET /api/v1/citas/rango-fechas - Obtener citas por rango de fechas
    @GetMapping("/rango-fechas")
    public List<Cita> obtenerCitasPorRangoFechas(@RequestParam String fechaInicio, @RequestParam String fechaFin) {
        LocalDate inicio = LocalDate.parse(fechaInicio);
        LocalDate fin = LocalDate.parse(fechaFin);
        return citaServicio.obtenerCitasPorRangoFechas(inicio, fin);
    }

    // GET /api/v1/citas/pendientes-hoy - Obtener citas pendientes para hoy
    @GetMapping("/pendientes-hoy")
    public List<Cita> obtenerCitasPendientesHoy() {
        return citaServicio.obtenerCitasPendientesHoy();
    }

    // GET /api/v1/citas/cliente/{clienteId} - Obtener citas de un cliente
    @GetMapping("/cliente/{clienteId}")
    public List<Cita> obtenerCitasPorCliente(@PathVariable Long clienteId) {
        return citaServicio.obtenerCitasPorCliente(clienteId);
    }

    // GET /api/v1/citas/con-tratamiento - Obtener citas con tratamiento
    @GetMapping("/con-tratamiento")
    public List<Cita> obtenerCitasConTratamiento() {
        return citaServicio.obtenerCitasConTratamiento();
    }

    // GET /api/v1/citas/reporte/estados - Reporte de citas por estado
    @GetMapping("/reporte/estados")
    public Map<String, Long> obtenerReporteCitasPorEstado() {
        return citaServicio.obtenerReporteCitasPorEstado();
    }
}
