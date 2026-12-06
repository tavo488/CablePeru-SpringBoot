package com.SistemaVentas.SpringBoot.dao.impl;

import com.SistemaVentas.SpringBoot.dao.SolicitudContratacionDao;
import com.SistemaVentas.SpringBoot.repository.SolicitudContratacionRepository;
import com.SistemaVentas.SpringBoot.model.SolicitudContratacion;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/** Implementación de {@link SolicitudContratacionDao}, apoyada en Spring Data JPA. */
@Repository
public class SolicitudContratacionDaoImpl implements SolicitudContratacionDao {

    private final SolicitudContratacionRepository solicitudRepository;

    public SolicitudContratacionDaoImpl(SolicitudContratacionRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    @Override
    public SolicitudContratacion guardar(SolicitudContratacion solicitud) {
        return solicitudRepository.save(solicitud);
    }

    @Override
    public Optional<SolicitudContratacion> buscarPorId(Integer idSolicitud) {
        return solicitudRepository.findById(idSolicitud);
    }

    @Override
    public List<SolicitudContratacion> listarTodos() {
        return solicitudRepository.findAll();
    }

    @Override
    public void eliminar(SolicitudContratacion solicitud) {
        solicitudRepository.delete(solicitud);
    }
}
