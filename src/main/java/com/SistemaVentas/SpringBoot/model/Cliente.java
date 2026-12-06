package com.SistemaVentas.SpringBoot.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCliente;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 50)
    private String userName;

    @Column(nullable = false, unique = true, length = 8)
    private String dni;

    @Column(nullable = false)
    private Integer telefono;

    @Column(nullable = false, unique = true, length = 150)
    private String correo;

    @Column(nullable = false, length = 200)
    private String direccion;

    /** Contraseña encriptada (BCrypt). */
    @Column(nullable = false)
    private String password;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SolicitudContratacion> solicitudes = new ArrayList<>();

    /** registrar(): carga los datos de un nuevo cliente (la contraseña llega ya codificada). */
    public void registrar(String nombre, String userName, String dni, Integer telefono,
                          String correo, String direccion, String passwordCodificada) {
        this.nombre = nombre;
        this.userName = userName;
        this.dni = dni;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.password = passwordCodificada;
    }

    /** actualizarDatos(): modifica los datos de contacto del cliente. */
    public void actualizarDatos(String nombre, Integer telefono, String correo, String direccion) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    /** actualizarIdentificacion(): cambia el usuario y el DNI (lo usa el administrador). */
    public void actualizarIdentificacion(String userName, String dni) {
        this.userName = userName;
        this.dni = dni;
    }

    /** actualizarPassword(): reemplaza la contraseña (llega ya codificada con BCrypt). */
    public void actualizarPassword(String passwordCodificada) {
        this.password = passwordCodificada;
    }

    /** realizarSolicitud(): crea una solicitud de contratación PENDIENTE de este cliente para un plan. */
    public SolicitudContratacion realizarSolicitud(Plan plan, String zonaCobertura) {
        SolicitudContratacion solicitud = new SolicitudContratacion();
        solicitud.registrarSolicitud(this, plan, zonaCobertura);
        this.solicitudes.add(solicitud);
        return solicitud;
    }

    //Constructor vacío (lo exige JPA), getters y setters 

    public Cliente() {
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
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

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<SolicitudContratacion> getSolicitudes() {
        return solicitudes;
    }

    public void setSolicitudes(List<SolicitudContratacion> solicitudes) {
        this.solicitudes = solicitudes;
    }
}
