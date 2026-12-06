package com.SistemaVentas.SpringBoot.dao;

import com.SistemaVentas.SpringBoot.model.Plan;

import java.util.List;
import java.util.Optional;

/**
 * DAO de Plan. Su implementación está en {@code dao.impl.PlanDaoImpl}. */
public interface PlanDao {

    Plan guardar(Plan plan);

    Optional<Plan> buscarPorId(Integer idPlan);

    List<Plan> listarTodos();

    void eliminar(Plan plan);
}
