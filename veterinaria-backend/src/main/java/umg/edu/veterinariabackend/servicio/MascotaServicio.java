package umg.edu.veterinariabackend.servicio;

import umg.edu.veterinariabackend.entidad.Mascota;
import umg.edu.veterinariabackend.entidad.Cliente;
import umg.edu.veterinariabackend.repositorio.MascotaRepositorio;
import umg.edu.veterinariabackend.repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class MascotaServicio {

    @Autowired
    private MascotaRepositorio mascotaRepositorio;

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    // Crear nueva mascota
    public Mascota crearMascota(Mascota mascota, Long clienteId) {
        Cliente cliente = clienteRepositorio.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + clienteId));

        mascota.setCliente(cliente);
        return mascotaRepositorio.save(mascota);
    }

    // Obtener todas las mascotas
    public List<Mascota> obtenerTodasMascotas() {
        return mascotaRepositorio.findAll();
    }

    // Obtener mascota por ID
    public Mascota obtenerMascotaPorId(Long id) {
        return mascotaRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada con ID: " + id));
    }

    // Actualizar mascota
    public Mascota actualizarMascota(Long id, Mascota mascotaActualizada) {
        Mascota mascotaExistente = obtenerMascotaPorId(id);

        mascotaExistente.setNombre(mascotaActualizada.getNombre());
        mascotaExistente.setEspecie(mascotaActualizada.getEspecie());
        mascotaExistente.setRaza(mascotaActualizada.getRaza());
        mascotaExistente.setFechaNacimiento(mascotaActualizada.getFechaNacimiento());

        return mascotaRepositorio.save(mascotaExistente);
    }

    // Eliminar mascota
    public void eliminarMascota(Long id) {
        Mascota mascota = obtenerMascotaPorId(id);
        mascotaRepositorio.delete(mascota);
    }

    // Obtener mascotas de un cliente
    public List<Mascota> obtenerMascotasPorCliente(Long clienteId) {
        return mascotaRepositorio.findByClienteId(clienteId);
    }

    // Buscar mascotas por nombre
    public List<Mascota> buscarMascotasPorNombre(String nombre) {
        return mascotaRepositorio.findByNombreContainingIgnoreCase(nombre);
    }

    // Buscar mascotas por especie
    public List<Mascota> buscarMascotasPorEspecie(String especie) {
        return mascotaRepositorio.findByEspecie(especie);
    }

    // Obtener historial médico completo de una mascota
    public Mascota obtenerHistorialMascota(Long mascotaId) {
        return mascotaRepositorio.findMascotaConHistorial(mascotaId)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada con ID: " + mascotaId));
    }

    // Reporte: mascotas por especie
    public Map<String, Long> obtenerReporteMascotasPorEspecie() {
        List<Object[]> resultados = mascotaRepositorio.contarMascotasPorEspecie();
        return resultados.stream()
                .collect(Collectors.toMap(
                        resultado -> (String) resultado[0],
                        resultado -> (Long) resultado[1]
                ));
    }

    // Obtener mascotas por email del cliente
    public List<Mascota> obtenerMascotasPorEmailCliente(String email) {
        return mascotaRepositorio.findByClienteEmail(email);
    }
}