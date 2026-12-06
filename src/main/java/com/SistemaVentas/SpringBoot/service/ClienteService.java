package com.SistemaVentas.SpringBoot.service;

import com.SistemaVentas.SpringBoot.dao.ClienteDao;
import com.SistemaVentas.SpringBoot.dao.EmpleadoDao;
import com.SistemaVentas.SpringBoot.dao.PlanDao;
import com.SistemaVentas.SpringBoot.dao.SolicitudContratacionDao;
import com.SistemaVentas.SpringBoot.model.Cliente;
import com.SistemaVentas.SpringBoot.model.Plan;
import com.SistemaVentas.SpringBoot.model.SolicitudContratacion;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * Capa de negocio (Service) del cliente: consulta, actualización de datos y
 * solicitudes de contratación. Depende únicamente de los DAO nunca de JPA directamente. */
@Service
@Transactional
public class ClienteService {

    private final ClienteDao clienteDao;
    private final PlanDao planDao;
    private final SolicitudContratacionDao solicitudDao;
    private final EmpleadoDao empleadoDao;
    private final PasswordEncoder passwordEncoder;

    public ClienteService(ClienteDao clienteDao, PlanDao planDao, SolicitudContratacionDao solicitudDao,
            EmpleadoDao empleadoDao, PasswordEncoder passwordEncoder) {
        this.clienteDao = clienteDao;
        this.planDao = planDao;
        this.solicitudDao = solicitudDao;
        this.empleadoDao = empleadoDao;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<Cliente> listar() {
        return clienteDao.listarTodos();
    }

    @Transactional(readOnly = true)
    public Cliente buscarPorUserName(String userName) {
        return clienteDao.buscarPorUserName(userName)
                .orElseThrow(() -> new IllegalArgumentException("El cliente no existe."));
    }

    public void actualizarDatos(String userName, String nombre, String telefono, String correo, String direccion,
            String passwordActual, String passwordNueva, String passwordConfirmar) {
        Cliente cliente = buscarPorUserName(userName);

        if (!correo.equalsIgnoreCase(cliente.getCorreo()) && clienteDao.existePorCorreo(correo)) {
            throw new IllegalStateException("Ese correo ya está registrado.");
        }

        boolean cambiaPassword = passwordNueva != null && !passwordNueva.isBlank();
        if (cambiaPassword) {
            if (passwordNueva.length() < 6) {
                throw new IllegalArgumentException("La contraseña nueva debe tener al menos 6 caracteres.");
            }
            if (!passwordNueva.equals(passwordConfirmar)) {
                throw new IllegalArgumentException("La confirmación no coincide con la contraseña nueva.");
            }
            if (passwordActual == null || !passwordEncoder.matches(passwordActual, cliente.getPassword())) {
                throw new IllegalArgumentException("La contraseña actual no es correcta.");
            }
        }

        actualizar(cliente, nombre, telefono, correo, direccion);
        if (cambiaPassword) {
            cliente.actualizarPassword(passwordEncoder.encode(passwordNueva));
            clienteDao.guardar(cliente);
        }
    }

    public void actualizarPorAdministrador(Integer idCliente, String nombre, String userName, String dni,
            String telefono, String correo, String direccion) {
        Cliente cliente = clienteDao.buscarPorId(idCliente)
                .orElseThrow(() -> new IllegalArgumentException("El cliente no existe."));

        userName = userName.trim();
        dni = dni.trim();
        if (userName.isEmpty()) {
            throw new IllegalArgumentException("El usuario no puede estar vacío.");
        }
        if (!dni.matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe tener 8 dígitos.");
        }
        if (!userName.equals(cliente.getUserName())
                && (clienteDao.existePorUserName(userName) || empleadoDao.existePorUserName(userName))) {
            throw new IllegalStateException("Ese nombre de usuario ya existe.");
        }
        if (!dni.equals(cliente.getDni()) && clienteDao.existePorDni(dni)) {
            throw new IllegalStateException("Ese DNI ya está registrado.");
        }
        if (!correo.equalsIgnoreCase(cliente.getCorreo()) && clienteDao.existePorCorreo(correo)) {
            throw new IllegalStateException("Ese correo ya está registrado.");
        }

        cliente.actualizarIdentificacion(userName, dni);
        actualizar(cliente, nombre, telefono, correo, direccion);
    }

    /**
     * Elimina la cuenta de un cliente (y, en cascada, sus solicitudes,
     * contrataciones e instalaciones). */
    public void eliminar(Integer idCliente) {
        Cliente cliente = clienteDao.buscarPorId(idCliente)
                .orElseThrow(() -> new IllegalArgumentException("El cliente no existe."));
        clienteDao.eliminar(cliente);
    }

    /** El propio cliente elimina su cuenta desde "Mi cuenta". */
    public void eliminarPropiaCuenta(String userName) {
        clienteDao.eliminar(buscarPorUserName(userName));
    }

    private void actualizar(Cliente cliente, String nombre, String telefono, String correo, String direccion) {
        Integer tel;
        try {
            tel = Integer.parseInt(telefono.replaceAll("\\s+", ""));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("El teléfono no es válido.");
        }
        cliente.actualizarDatos(nombre, tel, correo, direccion);
        clienteDao.guardar(cliente);
    }

    public SolicitudContratacion realizarSolicitud(String userName, Integer idPlan, String zonaCobertura) {
        Cliente cliente = buscarPorUserName(userName);
        Plan plan = planDao.buscarPorId(idPlan).orElseThrow(() -> new IllegalArgumentException("El plan no existe."));
        SolicitudContratacion solicitud = cliente.realizarSolicitud(plan, zonaCobertura);
        return solicitudDao.guardar(solicitud);
    }
}
