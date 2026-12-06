package com.SistemaVentas.SpringBoot.service;

import com.SistemaVentas.SpringBoot.dao.ClienteDao;
import com.SistemaVentas.SpringBoot.dao.EmpleadoDao;
import com.SistemaVentas.SpringBoot.model.Empleado;
import com.SistemaVentas.SpringBoot.model.RolEmpleado;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Capa de negocio (Service): gestión de empleados (atención al cliente,
 * técnicos y administradores). */
@Service
@Transactional
public class EmpleadoService {

    private final EmpleadoDao empleadoDao;
    private final ClienteDao clienteDao;
    private final PasswordEncoder passwordEncoder;

    public EmpleadoService(EmpleadoDao empleadoDao, ClienteDao clienteDao, PasswordEncoder passwordEncoder) {
        this.empleadoDao = empleadoDao;
        this.clienteDao = clienteDao;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<Empleado> listar() {
        return empleadoDao.listarTodos();
    }

    @Transactional(readOnly = true)
    public List<Empleado> listarTecnicos() {
        return empleadoDao.listarPorRol(RolEmpleado.TECNICO_CAMPO);
    }

    public void crear(String nombre, String userName, String correo, RolEmpleado rol, String password) {
        if (empleadoDao.existePorUserName(userName) || clienteDao.existePorUserName(userName)) {
            throw new IllegalStateException("Ese nombre de usuario ya existe.");
        }
        if (empleadoDao.existePorCorreo(correo)) {
            throw new IllegalStateException("Ese correo ya está registrado.");
        }
        Empleado empleado = new Empleado();
        empleado.setNombre(nombre);
        empleado.setUserName(userName);
        empleado.setCorreo(correo);
        empleado.setRol(rol);
        empleado.setPassword(passwordEncoder.encode(password));
        empleadoDao.guardar(empleado);
    }

    public void actualizar(Integer idEmpleado, String nombre, String userName, String correo, RolEmpleado rol,
            String nuevaPassword, String userNameActual) {
        Empleado empleado = empleadoDao.buscarPorId(idEmpleado)
                .orElseThrow(() -> new IllegalArgumentException("El empleado no existe."));

        userName = userName.trim();
        if (userName.isEmpty()) {
            throw new IllegalArgumentException("El usuario no puede estar vacío.");
        }
        boolean esMiCuenta = empleado.getUserName().equals(userNameActual);
        if (esMiCuenta && (!userName.equals(empleado.getUserName()) || rol != empleado.getRol())) {
            throw new IllegalStateException(
                    "No puedes cambiar tu propio usuario ni tu propio rol mientras tienes la sesión iniciada.");
        }
        if (!userName.equals(empleado.getUserName())
                && (empleadoDao.existePorUserName(userName) || clienteDao.existePorUserName(userName))) {
            throw new IllegalStateException("Ese nombre de usuario ya existe.");
        }
        if (!empleado.getCorreo().equalsIgnoreCase(correo) && empleadoDao.existePorCorreo(correo)) {
            throw new IllegalStateException("Ese correo ya está registrado.");
        }
        boolean cambiaPassword = nuevaPassword != null && !nuevaPassword.isBlank();
        if (cambiaPassword && nuevaPassword.length() < 6) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres.");
        }

        empleado.setNombre(nombre);
        empleado.setUserName(userName);
        empleado.setCorreo(correo);
        empleado.setRol(rol);
        if (cambiaPassword) {
            empleado.setPassword(passwordEncoder.encode(nuevaPassword));
        }
        empleadoDao.guardar(empleado);
    }

    /**
     * Elimina un empleado. No se puede eliminar la propia cuenta con la que se
     * inició sesión.  */
    public void eliminar(Integer idEmpleado, String userNameActual) {
        Empleado empleado = empleadoDao.buscarPorId(idEmpleado)
                .orElseThrow(() -> new IllegalArgumentException("El empleado no existe."));
        if (empleado.getUserName().equals(userNameActual)) {
            throw new IllegalStateException("No puedes eliminar la cuenta con la que iniciaste sesión.");
        }
        empleadoDao.eliminar(empleado);
    }
}
