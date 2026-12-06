package com.SistemaVentas.SpringBoot.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Entity
@Table(name = "solicitudes_contratacion")
public class SolicitudContratacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSolicitudContratacion;

    @Column(nullable = false)
    private LocalDate fechaSolicitud;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoSolicitud estado = EstadoSolicitud.PENDIENTE;

    @Column(nullable = false, length = 150)
    private String zonaCobertura;

    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "id_plan", nullable = false)
    private Plan plan;

    /** Empleado de atención al cliente que gestiona la solicitud. */
    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Empleado empleadoAsignado;

    @OneToMany(mappedBy = "solicitud", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Contratacion> contrataciones = new ArrayList<>();

    /** Distritos donde hoy existe cobertura técnica (se pasará a base de datos más adelante). */
    public static final List<String> ZONAS_CON_COBERTURA = List.of(
            "Los Olivos", "Puente Piedra", "Lurigancho", "Chosica", "San Martín de Porres", "Independencia");

    /** Devuelve el nombre oficial del distrito si tiene cobertura (sin importar mayúsculas), o vacío si no. */
    public static Optional<String> distritoConCobertura(String zona) {
        if (zona == null) {
            return Optional.empty();
        }
        return ZONAS_CON_COBERTURA.stream().filter(z -> z.equalsIgnoreCase(zona.trim())).findFirst();
    }

    /**
     * registrarSolicitud(): deja la solicitud PENDIENTE, con fecha de hoy, para un cliente y un plan.
     * Solo se registra si el distrito tiene cobertura; si no, lanza un error con los distritos disponibles.
     */
    public void registrarSolicitud(Cliente cliente, Plan plan, String zonaCobertura) {
        String distrito = distritoConCobertura(zonaCobertura).orElseThrow(() -> new IllegalStateException(
                "No tenemos cobertura en \"" + (zonaCobertura == null ? "" : zonaCobertura.trim())
                        + "\", por eso no se puede registrar la solicitud. Distritos con cobertura: "
                        + String.join(", ", ZONAS_CON_COBERTURA) + "."));
        this.cliente = cliente;
        this.plan = plan;
        this.zonaCobertura = distrito;
        this.fechaSolicitud = LocalDate.now();
        this.estado = EstadoSolicitud.PENDIENTE;
    }

    /** verificarCobertura(): indica si la zona de la solicitud tiene cobertura. */
    public boolean verificarCobertura() {
        return distritoConCobertura(zonaCobertura).isPresent();
    }

    /** actualizarEstado(): solo una solicitud PENDIENTE puede pasar a APROBADA o RECHAZADA. */
    public void actualizarEstado(EstadoSolicitud nuevoEstado) {
        if (estado != EstadoSolicitud.PENDIENTE) {
            throw new IllegalStateException("La solicitud ya fue " + estado.name().toLowerCase() + ".");
        }
        this.estado = nuevoEstado;
    }

    /** Código público de la solicitud (ej. SOL-000012), usado en el seguimiento. */
    public String codigo() {
        return String.format("SOL-%06d", idSolicitudContratacion);
    }

    //Constructor vacío (lo exige JPA), getters y setters 

    public SolicitudContratacion() {
    }

    public Integer getIdSolicitudContratacion() {
        return idSolicitudContratacion;
    }

    public void setIdSolicitudContratacion(Integer idSolicitudContratacion) {
        this.idSolicitudContratacion = idSolicitudContratacion;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public EstadoSolicitud getEstado() {
        return estado;
    }

    public void setEstado(EstadoSolicitud estado) {
        this.estado = estado;
    }

    public String getZonaCobertura() {
        return zonaCobertura;
    }

    public void setZonaCobertura(String zonaCobertura) {
        this.zonaCobertura = zonaCobertura;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    public Empleado getEmpleadoAsignado() {
        return empleadoAsignado;
    }

    public void setEmpleadoAsignado(Empleado empleadoAsignado) {
        this.empleadoAsignado = empleadoAsignado;
    }

    public List<Contratacion> getContrataciones() {
        return contrataciones;
    }

    public void setContrataciones(List<Contratacion> contrataciones) {
        this.contrataciones = contrataciones;
    }
}
