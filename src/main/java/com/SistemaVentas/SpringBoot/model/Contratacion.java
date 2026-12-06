package com.SistemaVentas.SpringBoot.model;

import jakarta.persistence.*;
import java.time.format.DateTimeFormatter;

import java.time.LocalDate;

@Entity
@Table(name = "contrataciones")
public class Contratacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idContratacion;

    @Column(nullable = false)
    private LocalDate fechaContratacion;

    @Column(nullable = false, unique = true, length = 30)
    private String numeroContrato;

    @ManyToOne
    @JoinColumn(name = "id_solicitud", nullable = false)
    private SolicitudContratacion solicitud;

    @OneToOne(mappedBy = "contratacion", cascade = CascadeType.ALL, orphanRemoval = true)
    private Instalacion instalacion;

    /** generarContrato(): crea el contrato de una solicitud APROBADA con su número correlativo. */
    public void generarContrato(SolicitudContratacion solicitud, long correlativo) {
        if (solicitud.getEstado() != EstadoSolicitud.APROBADA) {
            throw new IllegalStateException("Solo se genera contrato de solicitudes aprobadas.");
        }
        this.solicitud = solicitud;
        this.fechaContratacion = LocalDate.now();
        this.numeroContrato = String.format("CTR-%d-%05d", fechaContratacion.getYear(), correlativo);
        solicitud.getContrataciones().add(this);
    }

    /** consultarContrato(): resumen legible del contrato. */
    public String consultarContrato() {
        return numeroContrato + " · " + fechaContratacion.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                + " · " + solicitud.getPlan().getNombre() + " · " + solicitud.getCliente().getNombre();
    }

    //Constructor vacío (lo exige JPA), getters y setters 
    public Contratacion() {
    }

    public Integer getIdContratacion() {
        return idContratacion;
    }

    public void setIdContratacion(Integer idContratacion) {
        this.idContratacion = idContratacion;
    }

    public LocalDate getFechaContratacion() {
        return fechaContratacion;
    }

    public void setFechaContratacion(LocalDate fechaContratacion) {
        this.fechaContratacion = fechaContratacion;
    }

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public SolicitudContratacion getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(SolicitudContratacion solicitud) {
        this.solicitud = solicitud;
    }

    public Instalacion getInstalacion() {
        return instalacion;
    }

    public void setInstalacion(Instalacion instalacion) {
        this.instalacion = instalacion;
    }
}
