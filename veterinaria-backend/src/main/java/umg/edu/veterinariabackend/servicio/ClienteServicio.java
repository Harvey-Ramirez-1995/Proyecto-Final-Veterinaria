package umg.edu.veterinariabackend.servicio;

import umg.edu.veterinariabackend.entidad.Cliente;
import umg.edu.veterinariabackend.repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClienteServicio {

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    // Crear nuevo cliente
    public Cliente crearCliente(Cliente cliente) {
        // Verificar si el email ya existe
        if (clienteRepositorio.findByEmail(cliente.getEmail()).isPresent()) {
            throw new RuntimeException("El email " + cliente.getEmail() + " ya está registrado");
        }
        return clienteRepositorio.save(cliente);
    }

    // Obtener todos los clientes
    public List<Cliente> obtenerTodosClientes() {
        return clienteRepositorio.findAll();
    }

    // Obtener cliente por ID
    public Cliente obtenerClientePorId(Long id) {
        return clienteRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
    }

    // Actualizar cliente
    public Cliente actualizarCliente(Long id, Cliente clienteActualizado) {
        Cliente clienteExistente = obtenerClientePorId(id);

        // Verificar si el email cambió y si ya existe
        if (!clienteExistente.getEmail().equals(clienteActualizado.getEmail())) {
            if (clienteRepositorio.findByEmail(clienteActualizado.getEmail()).isPresent()) {
                throw new RuntimeException("El email " + clienteActualizado.getEmail() + " ya está registrado");
            }
        }

        clienteExistente.setNombre(clienteActualizado.getNombre());
        clienteExistente.setEmail(clienteActualizado.getEmail());
        clienteExistente.setTelefono(clienteActualizado.getTelefono());
        clienteExistente.setDireccion(clienteActualizado.getDireccion());

        return clienteRepositorio.save(clienteExistente);
    }

    // Eliminar cliente
    public void eliminarCliente(Long id) {
        Cliente cliente = obtenerClientePorId(id);
        clienteRepositorio.delete(cliente);
    }

    // Buscar clientes por nombre
    public List<Cliente> buscarClientesPorNombre(String nombre) {
        return clienteRepositorio.findByNombreContainingIgnoreCase(nombre);
    }

    // Buscar cliente por email
    public Cliente buscarClientePorEmail(String email) {
        return clienteRepositorio.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con email: " + email));
    }

    // Obtener clientes con mascotas
    public List<Cliente> obtenerClientesConMascotas() {
        return clienteRepositorio.findClientesConMascotas();
    }

    // Contar total de clientes
    public long contarTotalClientes() {
        return clienteRepositorio.contarTotalClientes();
    }
}
