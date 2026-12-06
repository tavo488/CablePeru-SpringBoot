package com.SistemaVentas.SpringBoot.dao.impl;

import com.SistemaVentas.SpringBoot.dao.EmpleadoDao;
import com.SistemaVentas.SpringBoot.repository.EmpleadoRepository;
import com.SistemaVentas.SpringBoot.model.Empleado;
import com.SistemaVentas.SpringBoot.model.RolEmpleado;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/** Implementación de {@link EmpleadoDao}, apoyada en Spring Data JPA ({@link EmpleadoRepository}). */
@Repository
public class EmpleadoDaoImpl implements EmpleadoDao {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoDaoImpl(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    @Override
    public Empleado guardar(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    @Override
    public Optional<Empleado> buscarPorId(Integer idEmpleado) {
        return empleadoRepository.findById(idEmpleado);
    }

    @Override
    public Optional<Empleado> buscarPorUserName(String userName) {
        return empleadoRepository.findByUserName(userName);
    }

    @Override
    public List<Empleado> listarTodos() {
        return empleadoRepository.findAll();
    }

    @Override
    public List<Empleado> listarPorRol(RolEmpleado rol) {
        return empleadoRepository.findByRol(rol);
    }

    @Override
    public void eliminar(Empleado empleado) {
        empleadoRepository.delete(empleado);
    }

    @Override
    public boolean existePorUserName(String userName) {
        return empleadoRepository.existsByUserName(userName);
    }

    @Override
    public boolean existePorCorreo(String correo) {
        return empleadoRepository.existsByCorreo(correo);
    }
}
