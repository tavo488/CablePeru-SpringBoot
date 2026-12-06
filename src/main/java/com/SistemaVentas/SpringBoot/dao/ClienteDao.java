package com.SistemaVentas.SpringBoot.dao;

import com.SistemaVentas.SpringBoot.model.Cliente;

import java.util.List;
import java.util.Optional;

/**
 * DAO (Data Access Object) de Cliente.
 * Define el contrato de acceso a datos que usa la capa de servicio, sin exponer
 * detalles de JPA/Hibernate: la capa de negocio (service) depende de esta
 * interfaz, nunca directamente de la tecnología de persistencia.
 * Su implementación está en {@code dao.impl.ClienteDaoImpl}. */
public interface ClienteDao {

    Cliente guardar(Cliente cliente);

    Optional<Cliente> buscarPorId(Integer idCliente);

    Optional<Cliente> buscarPorUserName(String userName);

    List<Cliente> listarTodos();

    void eliminar(Cliente cliente);

    boolean existePorUserName(String userName);

    boolean existePorCorreo(String correo);

    boolean existePorDni(String dni);
}
