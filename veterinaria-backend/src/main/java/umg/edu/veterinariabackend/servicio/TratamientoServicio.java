package umg.edu.veterinariabackend.servicio;

import umg.edu.veterinariabackend.entidad.Tratamiento;
import umg.edu.veterinariabackend.entidad.Cita;
import umg.edu.veterinariabackend.repositorio.TratamientoRepositorio;
import umg.edu.veterinariabackend.repositorio.CitaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class TratamientoServicio {

    @Autowired
    private TratamientoRepositorio tratamientoRepositorio;

    @Autowired
    private CitaRepositorio citaRepositorio;

    // Crear nuevo tratamiento
    public Tratamiento crearTratamiento(Tratamiento tratamiento, Long citaId) {
        Cita cita = citaRepositorio.findById(citaId)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con ID: " + citaId));

        // Verificar que la cita no tenga ya un tratamiento
        if (tratamientoRepositorio.findByCitaId(citaId) != null) {
            throw new RuntimeException("La cita ya tiene un tratamiento asociado");
        }

        tratamiento.setCita(cita);
        return tratamientoRepositorio.save(tratamiento);
    }

    // Obtener todos los tratamientos
    public List<Tratamiento> obtenerTodosTratamientos() {
        return tratamientoRepositorio.findAll();
    }

    // Obtener tratamiento por ID
    public Tratamiento obtenerTratamientoPorId(Long id) {
        return tratamientoRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Tratamiento no encontrado con ID: " + id));
    }

    // Actualizar tratamiento
    public Tratamiento actualizarTratamiento(Long id, Tratamiento tratamientoActualizado) {
        Tratamiento tratamientoExistente = obtenerTratamientoPorId(id);

        tratamientoExistente.setDescripcion(tratamientoActualizado.getDescripcion());
        tratamientoExistente.setMedicamentos(tratamientoActualizado.getMedicamentos());
        tratamientoExistente.setCosto(tratamientoActualizado.getCosto());

        return tratamientoRepositorio.save(tratamientoExistente);
    }

    // Eliminar tratamiento
    public void eliminarTratamiento(Long id) {
        Tratamiento tratamiento = obtenerTratamientoPorId(id);
        tratamientoRepositorio.delete(tratamiento);
    }

    // Obtener tratamiento por cita
    public Tratamiento obtenerTratamientoPorCita(Long citaId) {
        Tratamiento tratamiento = tratamientoRepositorio.findByCitaId(citaId);
        if (tratamiento == null) {
            throw new RuntimeException("No se encontró tratamiento para la cita ID: " + citaId);
        }
        return tratamiento;
    }

    // Buscar tratamientos por descripción
    public List<Tratamiento> buscarTratamientosPorDescripcion(String descripcion) {
        return tratamientoRepositorio.findByDescripcionContainingIgnoreCase(descripcion);
    }

    // Buscar tratamientos por medicamentos
    public List<Tratamiento> buscarTratamientosPorMedicamentos(String medicamentos) {
        return tratamientoRepositorio.findByMedicamentosContainingIgnoreCase(medicamentos);
    }

    // Buscar tratamientos por rango de costo
    public List<Tratamiento> buscarTratamientosPorRangoCosto(BigDecimal costoMin, BigDecimal costoMax) {
        return tratamientoRepositorio.findByCostoBetween(costoMin, costoMax);
    }

    // Obtener tratamientos sin facturar
    public List<Tratamiento> obtenerTratamientosSinFacturar() {
        return tratamientoRepositorio.findTratamientosSinFacturar();
    }

    // Obtener tratamientos por mascota
    public List<Tratamiento> obtenerTratamientosPorMascota(Long mascotaId) {
        return tratamientoRepositorio.findByMascotaId(mascotaId);
    }

    // Obtener tratamientos por cliente
    public List<Tratamiento> obtenerTratamientosPorCliente(Long clienteId) {
        return tratamientoRepositorio.findByClienteId(clienteId);
    }

    // Reporte: sumatoria de costos
    public BigDecimal obtenerSumatoriaCostos() {
        BigDecimal suma = tratamientoRepositorio.sumatoriaCostosTratamientos();
        return suma != null ? suma : BigDecimal.ZERO;
    }

    // Reporte: promedio de costos
    public Double obtenerPromedioCostos() {
        Double promedio = tratamientoRepositorio.promedioCostoTratamientos();
        return promedio != null ? promedio : 0.0;
    }
}
