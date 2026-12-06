package com.SistemaVentas.SpringBoot.dao;

import com.SistemaVentas.SpringBoot.model.Contratacion;

import java.util.List;
import java.util.Optional;

/**
 * DAO de Contratacion. Su implementación está en {@code dao.impl.ContratacionDaoImpl}. */
public interface ContratacionDao {

    Contratacion guardar(Contratacion contratacion);

    Optional<Contratacion> buscarPorId(Integer idContratacion);

    List<Contratacion> listarTodos();

    void eliminar(Contratacion contratacion);

    long contar();
}
