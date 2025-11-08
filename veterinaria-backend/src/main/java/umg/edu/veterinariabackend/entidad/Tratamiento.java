package umg.edu.veterinariabackend.entidad;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "tratamientos")
public class Tratamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La descripción del tratamiento es obligatoria")
    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "medicamentos", columnDefinition = "TEXT")
    private String medicamentos;

    @DecimalMin(value = "0.0", message = "El costo no puede ser negativo")
    @Column(name = "costo", nullable = false, precision = 10, scale = 2)
    private BigDecimal costo;

    // Relación 1:1 con Cita - UN tratamiento proviene de UNA cita
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cita_id", nullable = false)
    private Cita cita;

    // Relación N:N con Factura - MUCHOS tratamientos en MUCHAS facturas
    @ManyToMany(mappedBy = "tratamientos", fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"tratamientos"})
    private List<Factura> facturas = new ArrayList<>();

    // Constructores
    public Tratamiento() {
    }

    public Tratamiento(String descripcion, String medicamentos, BigDecimal costo, Cita cita) {
        this.descripcion = descripcion;
        this.medicamentos = medicamentos;
        this.costo = costo;
        this.cita = cita;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getMedicamentos() {
        return medicamentos;
    }

    public void setMedicamentos(String medicamentos) {
        this.medicamentos = medicamentos;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public Cita getCita() {
        return cita;
    }

    public void setCita(Cita cita) {
        this.cita = cita;
    }

    public List<Factura> getFacturas() {
        return facturas;
    }

    public void setFacturas(List<Factura> facturas) {
        this.facturas = facturas;
    }

    // Método toString para debugging
    @Override
    public String toString() {
        return "Tratamiento{" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", medicamentos='" + medicamentos + '\'' +
                ", costo=" + costo +
                ", cita=" + (cita != null ? cita.getId() : "null") +
                '}';
    }
}