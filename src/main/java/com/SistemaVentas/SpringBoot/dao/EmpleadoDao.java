package com.SistemaVentas.SpringBoot.dao;

import com.SistemaVentas.SpringBoot.model.Empleado;
import com.SistemaVentas.SpringBoot.model.RolEmpleado;

import java.util.List;
import java.util.Optional;

/**
 * DAO de Empleado. Su implementación está en {@code dao.impl.EmpleadoDaoImpl}. */
public interface EmpleadoDao {

    Empleado guardar(Empleado empleado);

    Optional<Empleado> buscarPorId(Integer idEmpleado);

    Optional<Empleado> buscarPorUserName(String userName);

    List<Empleado> listarTodos();

    List<Empleado> listarPorRol(RolEmpleado rol);

    void eliminar(Empleado empleado);

    boolean existePorUserName(String userName);

    boolean existePorCorreo(String correo);
}
