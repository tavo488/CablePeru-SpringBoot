package com.SistemaVentas.SpringBoot.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "instalaciones")
public class Instalacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idInstalacion;

    private LocalDate fechaProgramada;

    private LocalDate fechaRealizada;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoInstalacion estado = EstadoInstalacion.PROGRAMADA;

    @OneToOne
    @JoinColumn(name = "id_contratacion", nullable = false, unique = true)
    private Contratacion contratacion;

    /** Técnico de campo asignado a la instalación. */
    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Empleado empleadoAsignado;

    /** programarInstalacion(): agenda la instalación de un contrato con un técnico de campo. */
    public void programarInstalacion(Contratacion contratacion, LocalDate fecha, Empleado tecnico) {
        if (fecha == null || fecha.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha programada no puede ser anterior a hoy.");
        }
        this.contratacion = contratacion;
        this.fechaProgramada = fecha;
        this.empleadoAsignado = tecnico;
        this.fechaRealizada = null;
        this.estado = EstadoInstalacion.PROGRAMADA;
    }

    /** realizarInstalacion(): marca como REALIZADA una instalación programada. */
    public void realizarInstalacion() {
        if (estado != EstadoInstalacion.PROGRAMADA) {
            throw new IllegalStateException("Solo se puede realizar una instalación programada.");
        }
        this.estado = EstadoInstalacion.REALIZADA;
        this.fechaRealizada = LocalDate.now();
    }

    /** actualizarEstado(): REALIZADA o CANCELADA (solo desde PROGRAMADA). */
    public void actualizarEstado(EstadoInstalacion nuevoEstado) {
        if (nuevoEstado == EstadoInstalacion.REALIZADA) {
            realizarInstalacion();
            return;
        }
        if (nuevoEstado == EstadoInstalacion.CANCELADA && estado != EstadoInstalacion.PROGRAMADA) {
            throw new IllegalStateException("Solo se puede cancelar una instalación programada.");
        }
        this.estado = nuevoEstado;
    }

    //Constructor vacío (lo exige JPA), getters y setters 

    public Instalacion() {
    }

    public Integer getIdInstalacion() {
        return idInstalacion;
    }

    public void setIdInstalacion(Integer idInstalacion) {
        this.idInstalacion = idInstalacion;
    }

    public LocalDate getFechaProgramada() {
        return fechaProgramada;
    }

    public void setFechaProgramada(LocalDate fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }

    public LocalDate getFechaRealizada() {
        return fechaRealizada;
    }

    public void setFechaRealizada(LocalDate fechaRealizada) {
        this.fechaRealizada = fechaRealizada;
    }

    public EstadoInstalacion getEstado() {
        return estado;
    }

    public void setEstado(EstadoInstalacion estado) {
        this.estado = estado;
    }

    public Contratacion getContratacion() {
        return contratacion;
    }

    public void setContratacion(Contratacion contratacion) {
        this.contratacion = contratacion;
    }

    public Empleado getEmpleadoAsignado() {
        return empleadoAsignado;
    }

    public void setEmpleadoAsignado(Empleado empleadoAsignado) {
        this.empleadoAsignado = empleadoAsignado;
    }
}
