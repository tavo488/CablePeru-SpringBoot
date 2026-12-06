package com.SistemaVentas.SpringBoot.dao.impl;

import com.SistemaVentas.SpringBoot.dao.ContratacionDao;
import com.SistemaVentas.SpringBoot.repository.ContratacionRepository;
import com.SistemaVentas.SpringBoot.model.Contratacion;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/** Implementación de {@link ContratacionDao}, apoyada en Spring Data JPA. */
@Repository
public class ContratacionDaoImpl implements ContratacionDao {

    private final ContratacionRepository contratacionRepository;

    public ContratacionDaoImpl(ContratacionRepository contratacionRepository) {
        this.contratacionRepository = contratacionRepository;
    }

    @Override
    public Contratacion guardar(Contratacion contratacion) {
        return contratacionRepository.save(contratacion);
    }

    @Override
    public Optional<Contratacion> buscarPorId(Integer idContratacion) {
        return contratacionRepository.findById(idContratacion);
    }

    @Override
    public List<Contratacion> listarTodos() {
        return contratacionRepository.findAll();
    }

    @Override
    public void eliminar(Contratacion contratacion) {
        contratacionRepository.delete(contratacion);
    }

    @Override
    public long contar() {
        return contratacionRepository.count();
    }
}
