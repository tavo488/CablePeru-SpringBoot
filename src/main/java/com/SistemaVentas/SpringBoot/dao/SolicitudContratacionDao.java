package com.SistemaVentas.SpringBoot.dao;

import com.SistemaVentas.SpringBoot.model.SolicitudContratacion;

import java.util.List;
import java.util.Optional;

/**
 * DAO de SolicitudContratacion. Su implementación está en {@code dao.impl.SolicitudContratacionDaoImpl}. */
public interface SolicitudContratacionDao {

    SolicitudContratacion guardar(SolicitudContratacion solicitud);

    Optional<SolicitudContratacion> buscarPorId(Integer idSolicitud);

    List<SolicitudContratacion> listarTodos();

    void eliminar(SolicitudContratacion solicitud);
}
