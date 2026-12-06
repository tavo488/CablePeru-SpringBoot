package com.SistemaVentas.SpringBoot.dao;

import com.SistemaVentas.SpringBoot.model.Instalacion;

import java.util.List;
import java.util.Optional;

/**
 * DAO de Instalacion. Su implementación está en {@code dao.impl.InstalacionDaoImpl}. */
public interface InstalacionDao {

    Instalacion guardar(Instalacion instalacion);

    Optional<Instalacion> buscarPorId(Integer idInstalacion);

    List<Instalacion> listarTodos();

    /** Instalaciones asignadas a un empleado (técnico de campo). */
    List<Instalacion> listarPorEmpleadoAsignado(Integer idEmpleado);

    void eliminar(Instalacion instalacion);
}
