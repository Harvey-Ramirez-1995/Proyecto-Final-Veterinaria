package umg.edu.veterinariabackend.controlador;

import umg.edu.veterinariabackend.entidad.Mascota;
import umg.edu.veterinariabackend.servicio.MascotaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/mascotas")
public class MascotaControlador {

    @Autowired
    private MascotaServicio mascotaServicio;

    // GET /api/v1/mascotas - Obtener todas las mascotas
    @GetMapping
    public List<Mascota> obtenerTodasMascotas() {
        return mascotaServicio.obtenerTodasMascotas();
    }

    // GET /api/v1/mascotas/{id} - Obtener mascota por ID
    @GetMapping("/{id}")
    public ResponseEntity<Mascota> obtenerMascotaPorId(@PathVariable Long id) {
        try {
            Mascota mascota = mascotaServicio.obtenerMascotaPorId(id);
            return ResponseEntity.ok(mascota);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /api/v1/mascotas - Crear nueva mascota (con clienteId)
    @PostMapping
    public ResponseEntity<?> crearMascota(@Valid @RequestBody Mascota mascota, @RequestParam Long clienteId) {
        try {
            Mascota nuevaMascota = mascotaServicio.crearMascota(mascota, clienteId);
            return ResponseEntity.ok(nuevaMascota);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT /api/v1/mascotas/{id} - Actualizar mascota
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarMascota(@PathVariable Long id, @Valid @RequestBody Mascota mascota) {
        try {
            Mascota mascotaActualizada = mascotaServicio.actualizarMascota(id, mascota);
            return ResponseEntity.ok(mascotaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE /api/v1/mascotas/{id} - Eliminar mascota
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarMascota(@PathVariable Long id) {
        try {
            mascotaServicio.eliminarMascota(id);
            return ResponseEntity.ok().body("Mascota eliminada correctamente");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/v1/mascotas/cliente/{clienteId} - Obtener mascotas de un cliente
    @GetMapping("/cliente/{clienteId}")
    public List<Mascota> obtenerMascotasPorCliente(@PathVariable Long clienteId) {
        return mascotaServicio.obtenerMascotasPorCliente(clienteId);
    }

    // GET /api/v1/mascotas/buscar?nombre= - Buscar mascotas por nombre
    @GetMapping("/buscar")
    public List<Mascota> buscarMascotasPorNombre(@RequestParam String nombre) {
        return mascotaServicio.buscarMascotasPorNombre(nombre);
    }

    // GET /api/v1/mascotas/especie/{especie} - Buscar mascotas por especie
    @GetMapping("/especie/{especie}")
    public List<Mascota> buscarMascotasPorEspecie(@PathVariable String especie) {
        return mascotaServicio.buscarMascotasPorEspecie(especie);
    }

    // GET /api/v1/mascotas/historial/{mascotaId} - Historial médico completo (REPORTE 1)
    @GetMapping("/historial/{mascotaId}")
    public ResponseEntity<Mascota> obtenerHistorialMascota(@PathVariable Long mascotaId) {
        try {
            Mascota mascotaConHistorial = mascotaServicio.obtenerHistorialMascota(mascotaId);
            return ResponseEntity.ok(mascotaConHistorial);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/v1/mascotas/reporte/especies - Reporte de mascotas por especie
    @GetMapping("/reporte/especies")
    public Map<String, Long> obtenerReporteMascotasPorEspecie() {
        return mascotaServicio.obtenerReporteMascotasPorEspecie();
    }

    // GET /api/v1/mascotas/cliente-email/{email} - Obtener mascotas por email del cliente
    @GetMapping("/cliente-email/{email}")
    public List<Mascota> obtenerMascotasPorEmailCliente(@PathVariable String email) {
        return mascotaServicio.obtenerMascotasPorEmailCliente(email);
    }
}
