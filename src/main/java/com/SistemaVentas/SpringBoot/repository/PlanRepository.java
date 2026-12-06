package com.SistemaVentas.SpringBoot.repository;

import com.SistemaVentas.SpringBoot.model.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepository extends JpaRepository<Plan, Integer> {
}
