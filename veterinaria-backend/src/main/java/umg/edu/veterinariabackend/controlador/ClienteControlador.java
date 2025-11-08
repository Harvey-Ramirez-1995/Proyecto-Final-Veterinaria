package umg.edu.veterinariabackend.controlador;

import umg.edu.veterinariabackend.entidad.Cliente;
import umg.edu.veterinariabackend.servicio.ClienteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteControlador {

    @Autowired
    private ClienteServicio clienteServicio;

    // GET /api/v1/clientes - Obtener todos los clientes
    @GetMapping
    public List<Cliente> obtenerTodosClientes() {
        return clienteServicio.obtenerTodosClientes();
    }

    // GET /api/v1/clientes/{id} - Obtener cliente por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerClientePorId(@PathVariable Long id) {
        try {
            Cliente cliente = clienteServicio.obtenerClientePorId(id);
            return ResponseEntity.ok(cliente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /api/v1/clientes - Crear nuevo cliente
    @PostMapping
    public ResponseEntity<?> crearCliente(@Valid @RequestBody Cliente cliente) {
        try {
            Cliente nuevoCliente = clienteServicio.crearCliente(cliente);
            return ResponseEntity.ok(nuevoCliente);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT /api/v1/clientes/{id} - Actualizar cliente completo
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCliente(@PathVariable Long id, @Valid @RequestBody Cliente cliente) {
        try {
            Cliente clienteActualizado = clienteServicio.actualizarCliente(id, cliente);
            return ResponseEntity.ok(clienteActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE /api/v1/clientes/{id} - Eliminar cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCliente(@PathVariable Long id) {
        try {
            clienteServicio.eliminarCliente(id);
            return ResponseEntity.ok().body("Cliente eliminado correctamente");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/v1/clientes/buscar?nombre= - Buscar clientes por nombre
    @GetMapping("/buscar")
    public List<Cliente> buscarClientesPorNombre(@RequestParam String nombre) {
        return clienteServicio.buscarClientesPorNombre(nombre);
    }

    // GET /api/v1/clientes/email/{email} - Buscar cliente por email
    @GetMapping("/email/{email}")
    public ResponseEntity<Cliente> buscarClientePorEmail(@PathVariable String email) {
        try {
            Cliente cliente = clienteServicio.buscarClientePorEmail(email);
            return ResponseEntity.ok(cliente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/v1/clientes/con-mascotas - Obtener clientes con mascotas
    @GetMapping("/con-mascotas")
    public List<Cliente> obtenerClientesConMascotas() {
        return clienteServicio.obtenerClientesConMascotas();
    }

    // GET /api/v1/clientes/total - Contar total de clientes
    @GetMapping("/total")
    public ResponseEntity<Long> contarTotalClientes() {
        long total = clienteServicio.contarTotalClientes();
        return ResponseEntity.ok(total);
    }
}
