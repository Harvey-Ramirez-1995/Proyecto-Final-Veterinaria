package umg.edu.veterinariabackend.entidad;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;
import jakarta.validation.constraints.NotBlank;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La fecha es obligatoria")
    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @NotNull(message = "La hora es obligatoria")
    @Column(name = "hora", nullable = false)
    private LocalTime hora;

    @NotBlank(message = "El veterinario es obligatorio")
    @Column(name = "veterinario", nullable = false, length = 100)
    private String veterinario;

    @Column(name = "estado", nullable = false, length = 20)
    private String estado = "PROGRAMADA"; // PROGRAMADA, COMPLETADA, CANCELADA

    // Relación N:1 con Mascota - MUCHAS citas para UNA mascota
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "mascota_id", nullable = false)
    private Mascota mascota;

    // Relación 1:1 con Tratamiento - UNA cita genera UN tratamiento
    @OneToOne(mappedBy = "cita", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Tratamiento tratamiento;

    // Constructores
    public Cita() {
    }

    public Cita(LocalDate fecha, LocalTime hora, String veterinario, String estado, Mascota mascota) {
        this.fecha = fecha;
        this.hora = hora;
        this.veterinario = veterinario;
        this.estado = estado;
        this.mascota = mascota;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(String veterinario) {
        this.veterinario = veterinario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public Tratamiento getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(Tratamiento tratamiento) {
        this.tratamiento = tratamiento;
    }

    // Método toString para debugging
    @Override
    public String toString() {
        return "Cita{" +
                "id=" + id +
                ", fecha=" + fecha +
                ", hora=" + hora +
                ", veterinario='" + veterinario + '\'' +
                ", estado='" + estado + '\'' +
                ", mascota=" + (mascota != null ? mascota.getNombre() : "null") +
                '}';
    }
}
