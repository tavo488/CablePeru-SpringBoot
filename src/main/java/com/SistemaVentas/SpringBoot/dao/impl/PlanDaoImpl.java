package com.SistemaVentas.SpringBoot.dao.impl;

import com.SistemaVentas.SpringBoot.dao.PlanDao;
import com.SistemaVentas.SpringBoot.repository.PlanRepository;
import com.SistemaVentas.SpringBoot.model.Plan;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/** Implementación de {@link PlanDao}, apoyada en Spring Data JPA ({@link PlanRepository}). */
@Repository
public class PlanDaoImpl implements PlanDao {

    private final PlanRepository planRepository;

    public PlanDaoImpl(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    @Override
    public Plan guardar(Plan plan) {
        return planRepository.save(plan);
    }

    @Override
    public Optional<Plan> buscarPorId(Integer idPlan) {
        return planRepository.findById(idPlan);
    }

    @Override
    public List<Plan> listarTodos() {
        return planRepository.findAll();
    }

    @Override
    public void eliminar(Plan plan) {
        planRepository.delete(plan);
    }
}
