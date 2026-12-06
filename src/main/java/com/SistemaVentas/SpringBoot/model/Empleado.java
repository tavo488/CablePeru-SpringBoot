package com.SistemaVentas.SpringBoot.model;

import jakarta.persistence.*;
import java.util.Arrays;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "empleados")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEmpleado;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 50)
    private String userName;

    @Column(nullable = false, unique = true, length = 150)
    private String correo;

    /** Contraseña encriptada (BCrypt). */
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private RolEmpleado rol;

    @OneToMany(mappedBy = "empleadoAsignado")
    private List<SolicitudContratacion> solicitudesGestionadas = new ArrayList<>();

    @OneToMany(mappedBy = "empleadoAsignado")
    private List<Instalacion> instalacionesAsignadas = new ArrayList<>();

    /** gestionarSolicitud(): atención al cliente / administrador aprueba o rechaza una solicitud. */
    public void gestionarSolicitud(SolicitudContratacion solicitud, EstadoSolicitud nuevoEstado) {
        exigirRol("gestionar solicitudes", RolEmpleado.ATENCION_CLIENTE, RolEmpleado.ADMINISTRADOR);
        solicitud.actualizarEstado(nuevoEstado);
        solicitud.setEmpleadoAsignado(this);
    }

    /** programarInstalacion(): crea la instalación de un contrato y la asigna a un técnico de campo. */
    public Instalacion programarInstalacion(Contratacion contratacion, LocalDate fecha, Empleado tecnico) {
        exigirRol("programar instalaciones", RolEmpleado.ADMINISTRADOR);
        if (tecnico.getRol() != RolEmpleado.TECNICO_CAMPO) {
            throw new IllegalArgumentException("La instalación debe asignarse a un técnico de campo.");
        }
        Instalacion instalacion = new Instalacion();
        instalacion.programarInstalacion(contratacion, fecha, tecnico);
        contratacion.setInstalacion(instalacion);
        return instalacion;
    }

    /** actualizarEstado(): técnico de campo / administrador actualiza el estado de una instalación. */
    public void actualizarEstado(Instalacion instalacion, EstadoInstalacion nuevoEstado) {
        exigirRol("actualizar instalaciones", RolEmpleado.TECNICO_CAMPO, RolEmpleado.ADMINISTRADOR);
        instalacion.actualizarEstado(nuevoEstado);
    }

    private void exigirRol(String accion, RolEmpleado... permitidos) {
        if (!Arrays.asList(permitidos).contains(rol)) {
            throw new IllegalStateException("El rol " + rol + " no puede " + accion + ".");
        }
    }

    //Constructor vacío (lo exige JPA), getters y setters 

    public Empleado() {
    }

    public Integer getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Integer idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public RolEmpleado getRol() {
        return rol;
    }

    public void setRol(RolEmpleado rol) {
        this.rol = rol;
    }

    public List<SolicitudContratacion> getSolicitudesGestionadas() {
        return solicitudesGestionadas;
    }

    public void setSolicitudesGestionadas(List<SolicitudContratacion> solicitudesGestionadas) {
        this.solicitudesGestionadas = solicitudesGestionadas;
    }

    public List<Instalacion> getInstalacionesAsignadas() {
        return instalacionesAsignadas;
    }

    public void setInstalacionesAsignadas(List<Instalacion> instalacionesAsignadas) {
        this.instalacionesAsignadas = instalacionesAsignadas;
    }
}
