package com.SistemaVentas.SpringBoot.service;

import com.SistemaVentas.SpringBoot.dao.ContratacionDao;
import com.SistemaVentas.SpringBoot.dao.EmpleadoDao;
import com.SistemaVentas.SpringBoot.dao.SolicitudContratacionDao;
import com.SistemaVentas.SpringBoot.model.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

/** Capa de negocio (Service): solicitudes y contrataciones (aprobar/rechazar y generar contrato). */
@Service
@Transactional
public class SolicitudService {

    private final SolicitudContratacionDao solicitudDao;
    private final ContratacionDao contratacionDao;
    private final EmpleadoDao empleadoDao;

    public SolicitudService(SolicitudContratacionDao solicitudDao, ContratacionDao contratacionDao,
                            EmpleadoDao empleadoDao) {
        this.solicitudDao = solicitudDao;
        this.contratacionDao = contratacionDao;
        this.empleadoDao = empleadoDao;
    }

    @Transactional(readOnly = true)
    public List<SolicitudContratacion> listar() {
        return solicitudDao.listarTodos();
    }

    @Transactional(readOnly = true)
    public List<Contratacion> listarContrataciones() {
        return contratacionDao.listarTodos();
    }

    /** Aprueba o rechaza una solicitud. Al aprobar exige cobertura y genera el contrato. */
    public void resolver(Integer idSolicitud, EstadoSolicitud nuevoEstado, String userNameEmpleado) {
        if (nuevoEstado == EstadoSolicitud.PENDIENTE) {
            throw new IllegalArgumentException("Elige aprobar o rechazar.");
        }
        SolicitudContratacion solicitud = solicitudDao.buscarPorId(idSolicitud)
                .orElseThrow(() -> new IllegalArgumentException("La solicitud no existe."));
        Empleado empleado = empleadoDao.buscarPorUserName(userNameEmpleado)
                .orElseThrow(() -> new IllegalStateException("Solo el personal puede gestionar solicitudes."));

        if (nuevoEstado == EstadoSolicitud.APROBADA && !solicitud.verificarCobertura()) {
            throw new IllegalStateException("La zona \"" + solicitud.getZonaCobertura() + "\" no tiene cobertura.");
        }

        empleado.gestionarSolicitud(solicitud, nuevoEstado);

        if (nuevoEstado == EstadoSolicitud.APROBADA) {
            Contratacion contrato = new Contratacion();
            contrato.generarContrato(solicitud, contratacionDao.contar() + 1);
            contratacionDao.guardar(contrato);
        }
    }

    /** Elimina una solicitud. No se permite si ya fue aprobada (protege su contrato e instalación). */
    public void eliminarSolicitud(Integer idSolicitud) {
        SolicitudContratacion solicitud = solicitudDao.buscarPorId(idSolicitud)
                .orElseThrow(() -> new IllegalArgumentException("La solicitud no existe."));
        if (solicitud.getEstado() == EstadoSolicitud.APROBADA) {
            throw new IllegalStateException("No se puede eliminar una solicitud aprobada (tiene contrato asociado).");
        }
        // Se saca la solicitud de las listas de su cliente y su plan (relaciones con cascade)
        // para que el borrado se aplique correctamente al hacer flush.
        solicitud.getCliente().getSolicitudes().remove(solicitud);
        solicitud.getPlan().getSolicitudes().remove(solicitud);
        solicitudDao.eliminar(solicitud);
    }

    /** Elimina un contrato. No se permite si ya tiene una instalación asociada. */
    public void eliminarContratacion(Integer idContratacion) {
        Contratacion contrato = contratacionDao.buscarPorId(idContratacion)
                .orElseThrow(() -> new IllegalArgumentException("El contrato no existe."));
        if (contrato.getInstalacion() != null) {
            throw new IllegalStateException("No se puede eliminar un contrato que ya tiene una instalación.");
        }
        contrato.getSolicitud().getContrataciones().remove(contrato);
        contratacionDao.eliminar(contrato);
    }

    /** Consulta pública de cobertura: usa SolicitudContratacion.verificarCobertura() sobre una zona. */
    @Transactional(readOnly = true)
    public boolean verificarCobertura(String zona) {
        SolicitudContratacion consulta = new SolicitudContratacion();
        consulta.setZonaCobertura(zona);
        return consulta.verificarCobertura();
    }

    /** Seguimiento por código (SOL-000012 o solo el número). */
    @Transactional(readOnly = true)
    public Optional<SolicitudContratacion> buscarPorCodigo(String codigo) {
        try {
            int id = Integer.parseInt(codigo.trim().toUpperCase().replace("SOL-", ""));
            return solicitudDao.buscarPorId(id);
        } catch (NumberFormatException ex) {
            return Optional.empty();
        }
    }
}
