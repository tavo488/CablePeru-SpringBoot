package com.SistemaVentas.SpringBoot.dao.impl;

import com.SistemaVentas.SpringBoot.dao.ClienteDao;
import com.SistemaVentas.SpringBoot.repository.ClienteRepository;
import com.SistemaVentas.SpringBoot.model.Cliente;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ClienteDaoImpl implements ClienteDao {

    private final ClienteRepository clienteRepository;

    public ClienteDaoImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public Optional<Cliente> buscarPorId(Integer idCliente) {
        return clienteRepository.findById(idCliente);
    }

    @Override
    public Optional<Cliente> buscarPorUserName(String userName) {
        return clienteRepository.findByUserName(userName);
    }

    @Override
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public void eliminar(Cliente cliente) {
        clienteRepository.delete(cliente);
    }

    @Override
    public boolean existePorUserName(String userName) {
        return clienteRepository.existsByUserName(userName);
    }

    @Override
    public boolean existePorCorreo(String correo) {
        return clienteRepository.existsByCorreo(correo);
    }

    @Override
    public boolean existePorDni(String dni) {
        return clienteRepository.existsByDni(dni);
    }
}
