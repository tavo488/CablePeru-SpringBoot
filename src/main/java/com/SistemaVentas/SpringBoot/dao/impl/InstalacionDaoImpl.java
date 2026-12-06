package com.SistemaVentas.SpringBoot.dao.impl;

import com.SistemaVentas.SpringBoot.dao.InstalacionDao;
import com.SistemaVentas.SpringBoot.repository.InstalacionRepository;
import com.SistemaVentas.SpringBoot.model.Instalacion;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/** Implementación de {@link InstalacionDao}, apoyada en Spring Data JPA. */
@Repository
public class InstalacionDaoImpl implements InstalacionDao {

    private final InstalacionRepository instalacionRepository;

    public InstalacionDaoImpl(InstalacionRepository instalacionRepository) {
        this.instalacionRepository = instalacionRepository;
    }

    @Override
    public Instalacion guardar(Instalacion instalacion) {
        return instalacionRepository.save(instalacion);
    }

    @Override
    public Optional<Instalacion> buscarPorId(Integer idInstalacion) {
        return instalacionRepository.findById(idInstalacion);
    }

    @Override
    public List<Instalacion> listarTodos() {
        return instalacionRepository.findAll();
    }

    @Override
    public List<Instalacion> listarPorEmpleadoAsignado(Integer idEmpleado) {
        return instalacionRepository.findByEmpleadoAsignado_IdEmpleado(idEmpleado);
    }

    @Override
    public void eliminar(Instalacion instalacion) {
        instalacionRepository.delete(instalacion);
    }
}
