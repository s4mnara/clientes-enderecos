package com.samara.clientes.service;

import com.samara.clientes.dto.clienteDTO;
import com.samara.clientes.factory.enderecoFactory;
import com.samara.clientes.model.cliente;
import com.samara.clientes.model.endereco;
import com.samara.clientes.repository.clienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private clienteRepository clienteRepository;

    @Autowired
    private enderecoFactory enderecoFactory;

    public cliente salvarCliente(clienteDTO dto) {
        endereco endereco = enderecoFactory.criarEndereco(dto.getCep());

        cliente cliente = new cliente();
        cliente.setNome(dto.getNome());
        cliente.setEndereco(endereco);

        return clienteRepository.save(cliente);
    }

    public List<cliente> listarTodos() {
        return clienteRepository.findAll();
    }
}
