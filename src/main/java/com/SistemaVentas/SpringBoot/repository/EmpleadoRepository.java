package com.SistemaVentas.SpringBoot.repository;

import com.SistemaVentas.SpringBoot.model.Empleado;
import com.SistemaVentas.SpringBoot.model.RolEmpleado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {

    Optional<Empleado> findByUserName(String userName);

    boolean existsByUserName(String userName);

    boolean existsByCorreo(String correo);

    List<Empleado> findByRol(RolEmpleado rol);
}
