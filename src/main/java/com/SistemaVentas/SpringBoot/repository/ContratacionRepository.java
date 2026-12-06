package com.SistemaVentas.SpringBoot.repository;

import com.SistemaVentas.SpringBoot.model.Contratacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContratacionRepository extends JpaRepository<Contratacion, Integer> {
}
