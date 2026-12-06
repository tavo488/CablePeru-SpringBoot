package com.SistemaVentas.SpringBoot.service;

import com.SistemaVentas.SpringBoot.dao.ContratacionDao;
import com.SistemaVentas.SpringBoot.dao.EmpleadoDao;
import com.SistemaVentas.SpringBoot.dao.InstalacionDao;
import com.SistemaVentas.SpringBoot.model.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

/** Capa de negocio (Service): programación y seguimiento de instalaciones. */
@Service
@Transactional
public class InstalacionService {

    private final InstalacionDao instalacionDao;
    private final ContratacionDao contratacionDao;
    private final EmpleadoDao empleadoDao;

    public InstalacionService(InstalacionDao instalacionDao, ContratacionDao contratacionDao,
            EmpleadoDao empleadoDao) {
        this.instalacionDao = instalacionDao;
        this.contratacionDao = contratacionDao;
        this.empleadoDao = empleadoDao;
    }

    @Transactional(readOnly = true)
    public List<Instalacion> listarPara(String userNameEmpleado) {
        Empleado empleado = empleado(userNameEmpleado);
        return switch (empleado.getRol()) {
            case ADMINISTRADOR -> instalacionDao.listarTodos();
            case TECNICO_CAMPO -> instalacionDao.listarPorEmpleadoAsignado(empleado.getIdEmpleado());
            default -> throw new IllegalStateException("Tu rol no tiene acceso a las instalaciones.");
        };
    }

    public void programar(Integer idContratacion, LocalDate fecha, Integer idTecnico, String userNameEmpleado) {
        Contratacion contrato = contratacionDao.buscarPorId(idContratacion)
                .orElseThrow(() -> new IllegalArgumentException("El contrato no existe."));
        if (contrato.getInstalacion() != null) {
            throw new IllegalStateException("Ese contrato ya tiene una instalación.");
        }
        Empleado tecnico = empleadoDao.buscarPorId(idTecnico)
                .orElseThrow(() -> new IllegalArgumentException("El técnico no existe."));
        Empleado empleado = empleado(userNameEmpleado);
        instalacionDao.guardar(empleado.programarInstalacion(contrato, fecha, tecnico));
    }

    public void actualizarEstado(Integer idInstalacion, EstadoInstalacion nuevoEstado, String userNameEmpleado) {
        Instalacion instalacion = instalacionDao.buscarPorId(idInstalacion)
                .orElseThrow(() -> new IllegalArgumentException("La instalación no existe."));
        Empleado empleado = empleado(userNameEmpleado);

        // Un técnico solo puede actualizar las instalaciones que le asignaron a él.
        if (empleado.getRol() == RolEmpleado.TECNICO_CAMPO) {
            Empleado asignado = instalacion.getEmpleadoAsignado();
            if (asignado == null || !asignado.getIdEmpleado().equals(empleado.getIdEmpleado())) {
                throw new IllegalStateException("Esta instalación no está asignada a ti.");
            }
        }
        empleado.actualizarEstado(instalacion, nuevoEstado);
    }

    /**
     * Elimina una instalación programada por error. No se permite si ya fue
     * realizada o cancelada (se conserva el historial).     */
    public void eliminar(Integer idInstalacion) {
        Instalacion instalacion = instalacionDao.buscarPorId(idInstalacion)
                .orElseThrow(() -> new IllegalArgumentException("La instalación no existe."));
        if (instalacion.getEstado() != EstadoInstalacion.PROGRAMADA) {
            throw new IllegalStateException("Solo se puede eliminar una instalación que aún está programada.");
        }
        Contratacion contrato = instalacion.getContratacion();
        if (contrato != null) {
            contrato.setInstalacion(null);
        }
        instalacionDao.eliminar(instalacion);
    }

    private Empleado empleado(String userName) {
        return empleadoDao.buscarPorUserName(userName)
                .orElseThrow(() -> new IllegalStateException("Solo el personal puede gestionar instalaciones."));
    }
}
