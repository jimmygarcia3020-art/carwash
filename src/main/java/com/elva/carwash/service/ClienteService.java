package com.elva.carwash.service;

import com.elva.carwash.model.Cliente;
import com.elva.carwash.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    //Listar todos los clientes
    public List<Cliente> listarTodos(){
        return clienteRepository.findAll();
    }

    //Obtener cliente por id
    public Optional<Cliente> buscarPorId(Integer id){
        return clienteRepository.findById(id);
    }


    //crear cliente
    public Cliente crearCliente(Cliente cliente){
        return clienteRepository.save(cliente);
    }

    //actualizar cliente
    public Cliente actualizarCliente(Integer id, Cliente cliente){
        cliente.setId(id);
        return clienteRepository.save(cliente);
    }

    public void eliminarCliente(Integer id) {
        clienteRepository.deleteById(id);
    }
}
