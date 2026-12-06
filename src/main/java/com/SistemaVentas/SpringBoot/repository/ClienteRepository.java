package com.SistemaVentas.SpringBoot.repository;

import com.SistemaVentas.SpringBoot.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    Optional<Cliente> findByUserName(String userName);

    boolean existsByUserName(String userName);

    boolean existsByCorreo(String correo);

    boolean existsByDni(String dni);
}
