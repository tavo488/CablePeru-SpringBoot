package com.SistemaVentas.SpringBoot.service;

import com.SistemaVentas.SpringBoot.dao.ClienteDao;
import com.SistemaVentas.SpringBoot.model.Cliente;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Contiene la lógica de negocio del registro de nuevos clientes desde el
 * formulario público "registro.html".
 */
@Service
public class RegistroService {

    private final ClienteDao clienteDao;
    private final PasswordEncoder passwordEncoder;

    public RegistroService(ClienteDao clienteDao, PasswordEncoder passwordEncoder) {
        this.clienteDao = clienteDao;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Valida y registra un nuevo cliente. */
    public ResultadoRegistro registrarCliente(String nombre, String userName, String dni,
            String telefono, String correo, String direccion,
            String password) {

        if (clienteDao.existePorUserName(userName)) {
            return ResultadoRegistro.error("usuarioExistente");
        }

        if (clienteDao.existePorCorreo(correo)) {
            return ResultadoRegistro.error("correoExistente");
        }

        if (clienteDao.existePorDni(dni)) {
            return ResultadoRegistro.error("dniExistente");
        }

        Integer telefonoNumerico;
        try {
            telefonoNumerico = Integer.parseInt(telefono.replaceAll("\\s+", ""));
        } catch (NumberFormatException ex) {
            return ResultadoRegistro.error("telefonoInvalido");
        }

        Cliente cliente = new Cliente();
        cliente.registrar(nombre, userName, dni, telefonoNumerico, correo, direccion,
                passwordEncoder.encode(password));

        clienteDao.guardar(cliente);

        return ResultadoRegistro.exito();
    }

    public static final class ResultadoRegistro {

        private final boolean exitoso;
        private final String codigoError;

        private ResultadoRegistro(boolean exitoso, String codigoError) {
            this.exitoso = exitoso;
            this.codigoError = codigoError;
        }

        public static ResultadoRegistro exito() {
            return new ResultadoRegistro(true, null);
        }

        public static ResultadoRegistro error(String codigoError) {
            return new ResultadoRegistro(false, codigoError);
        }

        public boolean isExitoso() {
            return exitoso;
        }

        public String getCodigoError() {
            return codigoError;
        }
    }
}
