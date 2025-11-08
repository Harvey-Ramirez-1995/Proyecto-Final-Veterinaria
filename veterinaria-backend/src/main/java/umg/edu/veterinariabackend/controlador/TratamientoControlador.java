package umg.edu.veterinariabackend.controlador;

import umg.edu.veterinariabackend.entidad.Tratamiento;
import umg.edu.veterinariabackend.servicio.TratamientoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tratamientos")
public class TratamientoControlador {

    @Autowired
    private TratamientoServicio tratamientoServicio;

    // GET /api/v1/tratamientos - Obtener todos los tratamientos
    @GetMapping
    public List<Tratamiento> obtenerTodosTratamientos() {
        return tratamientoServicio.obtenerTodosTratamientos();
    }

    // GET /api/v1/tratamientos/{id} - Obtener tratamiento por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tratamiento> obtenerTratamientoPorId(@PathVariable Long id) {
        try {
            Tratamiento tratamiento = tratamientoServicio.obtenerTratamientoPorId(id);
            return ResponseEntity.ok(tratamiento);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /api/v1/tratamientos - Crear nuevo tratamiento (con citaId)
    @PostMapping
    public ResponseEntity<?> crearTratamiento(@Valid @RequestBody Tratamiento tratamiento, @RequestParam Long citaId) {
        try {
            Tratamiento nuevoTratamiento = tratamientoServicio.crearTratamiento(tratamiento, citaId);
            return ResponseEntity.ok(nuevoTratamiento);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT /api/v1/tratamientos/{id} - Actualizar tratamiento
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarTratamiento(@PathVariable Long id, @Valid @RequestBody Tratamiento tratamiento) {
        try {
            Tratamiento tratamientoActualizado = tratamientoServicio.actualizarTratamiento(id, tratamiento);
            return ResponseEntity.ok(tratamientoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE /api/v1/tratamientos/{id} - Eliminar tratamiento
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarTratamiento(@PathVariable Long id) {
        try {
            tratamientoServicio.eliminarTratamiento(id);
            return ResponseEntity.ok().body("Tratamiento eliminado correctamente");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/v1/tratamientos/cita/{citaId} - Obtener tratamiento por cita
    @GetMapping("/cita/{citaId}")
    public ResponseEntity<Tratamiento> obtenerTratamientoPorCita(@PathVariable Long citaId) {
        try {
            Tratamiento tratamiento = tratamientoServicio.obtenerTratamientoPorCita(citaId);
            return ResponseEntity.ok(tratamiento);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/v1/tratamientos/buscar-descripcion - Buscar tratamientos por descripción
    @GetMapping("/buscar-descripcion")
    public List<Tratamiento> buscarTratamientosPorDescripcion(@RequestParam String descripcion) {
        return tratamientoServicio.buscarTratamientosPorDescripcion(descripcion);
    }

    // GET /api/v1/tratamientos/buscar-medicamentos - Buscar tratamientos por medicamentos
    @GetMapping("/buscar-medicamentos")
    public List<Tratamiento> buscarTratamientosPorMedicamentos(@RequestParam String medicamentos) {
        return tratamientoServicio.buscarTratamientosPorMedicamentos(medicamentos);
    }

    // GET /api/v1/tratamientos/rango-costo - Buscar tratamientos por rango de costo
    @GetMapping("/rango-costo")
    public List<Tratamiento> buscarTratamientosPorRangoCosto(@RequestParam BigDecimal costoMin, @RequestParam BigDecimal costoMax) {
        return tratamientoServicio.buscarTratamientosPorRangoCosto(costoMin, costoMax);
    }

    // GET /api/v1/tratamientos/sin-facturar - Obtener tratamientos sin facturar
    @GetMapping("/sin-facturar")
    public List<Tratamiento> obtenerTratamientosSinFacturar() {
        return tratamientoServicio.obtenerTratamientosSinFacturar();
    }

    // GET /api/v1/tratamientos/mascota/{mascotaId} - Obtener tratamientos por mascota
    @GetMapping("/mascota/{mascotaId}")
    public List<Tratamiento> obtenerTratamientosPorMascota(@PathVariable Long mascotaId) {
        return tratamientoServicio.obtenerTratamientosPorMascota(mascotaId);
    }

    // GET /api/v1/tratamientos/cliente/{clienteId} - Obtener tratamientos por cliente
    @GetMapping("/cliente/{clienteId}")
    public List<Tratamiento> obtenerTratamientosPorCliente(@PathVariable Long clienteId) {
        return tratamientoServicio.obtenerTratamientosPorCliente(clienteId);
    }

    // GET /api/v1/tratamientos/reporte/sumatoria-costos - Reporte: sumatoria de costos
    @GetMapping("/reporte/sumatoria-costos")
    public ResponseEntity<BigDecimal> obtenerSumatoriaCostos() {
        BigDecimal suma = tratamientoServicio.obtenerSumatoriaCostos();
        return ResponseEntity.ok(suma);
    }

    // GET /api/v1/tratamientos/reporte/promedio-costos - Reporte: promedio de costos
    @GetMapping("/reporte/promedio-costos")
    public ResponseEntity<Double> obtenerPromedioCostos() {
        Double promedio = tratamientoServicio.obtenerPromedioCostos();
        return ResponseEntity.ok(promedio);
    }
}
