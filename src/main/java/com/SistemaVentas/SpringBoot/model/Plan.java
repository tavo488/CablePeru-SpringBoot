package com.SistemaVentas.SpringBoot.model;

import jakarta.persistence.*;
import java.util.Locale;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "planes")
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPlan;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoPlan tipo;

    @Column(nullable = false)
    private Double precio;

    @Column(length = 500)
    private String descripcion;

    @OneToMany(mappedBy = "plan", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SolicitudContratacion> solicitudes = new ArrayList<>();

    /** imagenUrl(): imagen representativa según el tipo de plan (Internet, TV o Combo). */
    public String imagenUrl() {
        return switch (tipo) {
            case INTERNET -> "/img/planes/internet.jpg";
            case TV -> "/img/planes/tv.jpg";
            case COMBO -> "/img/planes/combo.jpg";
        };
    }

    /** consultarPlan(): resumen legible del plan. */
    public String consultarPlan() {
        return String.format(Locale.ROOT, "%s (%s) - S/ %.2f/mes", nombre, tipo, precio);
    }

    /** actualizarPlan(): modifica los datos del plan. */
    public void actualizarPlan(String nombre, TipoPlan tipo, Double precio, String descripcion) {
        if (precio == null || precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    //Constructor vacío (lo exige JPA), getters y setters 

    public Plan() {
    }

    public Integer getIdPlan() {
        return idPlan;
    }

    public void setIdPlan(Integer idPlan) {
        this.idPlan = idPlan;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoPlan getTipo() {
        return tipo;
    }

    public void setTipo(TipoPlan tipo) {
        this.tipo = tipo;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<SolicitudContratacion> getSolicitudes() {
        return solicitudes;
    }

    public void setSolicitudes(List<SolicitudContratacion> solicitudes) {
        this.solicitudes = solicitudes;
    }
}
