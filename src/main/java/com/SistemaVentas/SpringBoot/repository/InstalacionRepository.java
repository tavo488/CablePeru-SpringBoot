package com.SistemaVentas.SpringBoot.repository;

import com.SistemaVentas.SpringBoot.model.Instalacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InstalacionRepository extends JpaRepository<Instalacion, Integer> {

    /** Instalaciones asignadas a un empleado (técnico de campo). */
    List<Instalacion> findByEmpleadoAsignado_IdEmpleado(Integer idEmpleado);
}
