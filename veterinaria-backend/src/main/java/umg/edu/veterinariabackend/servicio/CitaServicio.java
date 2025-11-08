package umg.edu.veterinariabackend.servicio;

import umg.edu.veterinariabackend.entidad.Cita;
import umg.edu.veterinariabackend.entidad.Mascota;
import umg.edu.veterinariabackend.repositorio.CitaRepositorio;
import umg.edu.veterinariabackend.repositorio.MascotaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class CitaServicio {

    @Autowired
    private CitaRepositorio citaRepositorio;

    @Autowired
    private MascotaRepositorio mascotaRepositorio;

    // Crear nueva cita
    public Cita crearCita(Cita cita, Long mascotaId) {
        Mascota mascota = mascotaRepositorio.findById(mascotaId)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada con ID: " + mascotaId));

        cita.setMascota(mascota);
        return citaRepositorio.save(cita);
    }

    // Obtener todas las citas
    public List<Cita> obtenerTodasCitas() {
        return citaRepositorio.findAll();
    }

    // Obtener cita por ID
    public Cita obtenerCitaPorId(Long id) {
        return citaRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con ID: " + id));
    }

    // Actualizar cita
    public Cita actualizarCita(Long id, Cita citaActualizada) {
        Cita citaExistente = obtenerCitaPorId(id);

        citaExistente.setFecha(citaActualizada.getFecha());
        citaExistente.setHora(citaActualizada.getHora());
        citaExistente.setVeterinario(citaActualizada.getVeterinario());
        citaExistente.setEstado(citaActualizada.getEstado());

        return citaRepositorio.save(citaExistente);
    }

    // Eliminar cita
    public void eliminarCita(Long id) {
        Cita cita = obtenerCitaPorId(id);
        citaRepositorio.delete(cita);
    }

    // Cambiar estado de cita
    public Cita cambiarEstadoCita(Long id, String nuevoEstado) {
        Cita cita = obtenerCitaPorId(id);

        if (!esEstadoValido(nuevoEstado)) {
            throw new RuntimeException("Estado no válido: " + nuevoEstado);
        }

        cita.setEstado(nuevoEstado);
        return citaRepositorio.save(cita);
    }

    // Validar estado
    private boolean esEstadoValido(String estado) {
        return estado.equals("PROGRAMADA") ||
                estado.equals("COMPLETADA") ||
                estado.equals("CANCELADA");
    }

    // Obtener citas por fecha
    public List<Cita> obtenerCitasPorFecha(LocalDate fecha) {
        return citaRepositorio.findByFecha(fecha);
    }

    // Obtener citas por estado
    public List<Cita> obtenerCitasPorEstado(String estado) {
        return citaRepositorio.findByEstado(estado);
    }

    // Obtener citas por rango de fechas
    public List<Cita> obtenerCitasPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        return citaRepositorio.findByFechaBetween(fechaInicio, fechaFin);
    }

    // Obtener citas pendientes para hoy
    public List<Cita> obtenerCitasPendientesHoy() {
        return citaRepositorio.findCitasPendientesHoy(LocalDate.now());
    }

    // Obtener citas de un cliente
    public List<Cita> obtenerCitasPorCliente(Long clienteId) {
        return citaRepositorio.findByClienteId(clienteId);
    }

    // Obtener citas con tratamiento (para facturación)
    public List<Cita> obtenerCitasConTratamiento() {
        return citaRepositorio.findCitasConTratamiento();
    }

    // Reporte: citas por estado
    public Map<String, Long> obtenerReporteCitasPorEstado() {
        List<Object[]> resultados = citaRepositorio.contarCitasPorEstado();
        return resultados.stream()
                .collect(Collectors.toMap(
                        resultado -> (String) resultado[0],
                        resultado -> (Long) resultado[1]
                ));
    }
}