package com.SistemaVentas.SpringBoot.security;

import com.SistemaVentas.SpringBoot.model.Cliente;
import com.SistemaVentas.SpringBoot.model.Empleado;
import com.SistemaVentas.SpringBoot.dao.ClienteDao;
import com.SistemaVentas.SpringBoot.dao.EmpleadoDao;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Servicio de autenticación unificado. */
@Service
public class AppUserDetailsService implements UserDetailsService {

    private final ClienteDao clienteDao;
    private final EmpleadoDao empleadoDao;

    public AppUserDetailsService(ClienteDao clienteDao,
            EmpleadoDao empleadoDao) {
        this.clienteDao = clienteDao;
        this.empleadoDao = empleadoDao;
    }

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {

        return empleadoDao.buscarPorUserName(userName)
                .map(this::construirDesdeEmpleado)
                .or(() -> clienteDao.buscarPorUserName(userName).map(this::construirDesdeCliente))
                .orElseThrow(() -> new UsernameNotFoundException("No existe una cuenta con el usuario: " + userName));
    }

    private UserDetails construirDesdeEmpleado(Empleado empleado) {
        return User.withUsername(empleado.getUserName())
                .password(empleado.getPassword())
                .authorities("ROLE_" + empleado.getRol().name())
                .build();
    }

    private UserDetails construirDesdeCliente(Cliente cliente) {
        return User.withUsername(cliente.getUserName())
                .password(cliente.getPassword())
                .authorities("ROLE_CLIENTE")
                .build();
    }
}
