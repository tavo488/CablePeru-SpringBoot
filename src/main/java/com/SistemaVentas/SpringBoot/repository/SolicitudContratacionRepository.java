package com.SistemaVentas.SpringBoot.repository;

import com.SistemaVentas.SpringBoot.model.SolicitudContratacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitudContratacionRepository extends JpaRepository<SolicitudContratacion, Integer> {
}
