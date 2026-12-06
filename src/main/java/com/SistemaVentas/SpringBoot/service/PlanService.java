package com.SistemaVentas.SpringBoot.service;

import com.SistemaVentas.SpringBoot.dao.PlanDao;
import com.SistemaVentas.SpringBoot.model.Plan;
import com.SistemaVentas.SpringBoot.model.TipoPlan;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Capa de negocio (Service) de los planes (Plan.consultarPlan / actualizarPlan). */
@Service
@Transactional
public class PlanService {

    private final PlanDao planDao;

    public PlanService(PlanDao planDao) {
        this.planDao = planDao;
    }

    @Transactional(readOnly = true)
    public List<Plan> listar() {
        return planDao.listarTodos();
    }

    /** Crea un plan (id nulo) o actualiza uno existente. */
    public void guardar(Integer idPlan, String nombre, TipoPlan tipo, Double precio, String descripcion) {
        Plan plan = (idPlan == null)
                ? new Plan()
                : planDao.buscarPorId(idPlan).orElseThrow(() -> new IllegalArgumentException("El plan no existe."));
        plan.actualizarPlan(nombre, tipo, precio, descripcion);
        planDao.guardar(plan);
    }

    public void eliminar(Integer idPlan) {
        Plan plan = planDao.buscarPorId(idPlan).orElseThrow(() -> new IllegalArgumentException("El plan no existe."));
        if (!plan.getSolicitudes().isEmpty()) {
            throw new IllegalStateException("No se puede eliminar un plan que ya tiene solicitudes.");
        }
        planDao.eliminar(plan);
    }
}
