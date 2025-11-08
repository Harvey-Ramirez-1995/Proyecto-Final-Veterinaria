package umg.edu.veterinariabackend.entidad;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "facturas")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @DecimalMin(value = "0.0", message = "El total no puede ser negativo")
    @Column(name = "total", nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

    // Datos fiscales para Guatemala
    @NotBlank(message = "El NIT es obligatorio")
    @Size(min = 2, max = 20, message = "El NIT debe tener entre 2 y 20 caracteres")
    @Column(name = "nit", nullable = false, length = 20)
    private String nit;

    @NotBlank(message = "El nombre fiscal es obligatorio")
    @Size(min = 2, max = 200, message = "El nombre fiscal debe tener entre 2 y 200 caracteres")
    @Column(name = "nombre_fiscal", nullable = false, length = 200)
    private String nombreFiscal;

    @Column(name = "direccion_fiscal", length = 300)
    private String direccionFiscal;

    // Relación N:1 con Cliente - MUCHAS facturas para UN cliente
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    // Relación N:N con Tratamiento - MUCHAS facturas contienen MUCHOS tratamientos
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "factura_tratamientos",
            joinColumns = @JoinColumn(name = "factura_id"),
            inverseJoinColumns = @JoinColumn(name = "tratamiento_id")
    )
    @JsonIgnoreProperties({"facturas", "cita"})
    private List<Tratamiento> tratamientos = new ArrayList<>();

    // Constructores
    public Factura() {
        this.fecha = LocalDateTime.now(); // Fecha actual por defecto
    }

    public Factura(BigDecimal total, String nit, String nombreFiscal, String direccionFiscal, Cliente cliente) {
        this.fecha = LocalDateTime.now();
        this.total = total;
        this.nit = nit;
        this.nombreFiscal = nombreFiscal;
        this.direccionFiscal = direccionFiscal;
        this.cliente = cliente;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombreFiscal() {
        return nombreFiscal;
    }

    public void setNombreFiscal(String nombreFiscal) {
        this.nombreFiscal = nombreFiscal;
    }

    public String getDireccionFiscal() {
        return direccionFiscal;
    }

    public void setDireccionFiscal(String direccionFiscal) {
        this.direccionFiscal = direccionFiscal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Tratamiento> getTratamientos() {
        return tratamientos;
    }

    public void setTratamientos(List<Tratamiento> tratamientos) {
        this.tratamientos = tratamientos;
    }

    // Método toString para debugging
    @Override
    public String toString() {
        return "Factura{" +
                "id=" + id +
                ", fecha=" + fecha +
                ", total=Q" + total +
                ", nit='" + nit + '\'' +
                ", nombreFiscal='" + nombreFiscal + '\'' +
                ", cliente=" + (cliente != null ? cliente.getNombre() : "null") +
                '}';
    }
}