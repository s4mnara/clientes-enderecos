package com.samara.clientes.controller;

import com.samara.clientes.dto.clienteDTO;
import com.samara.clientes.model.cliente;
import com.samara.clientes.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ResponseEntity<cliente> cadastrar(@RequestBody clienteDTO dto) {
        cliente cliente = clienteService.salvarCliente(dto);
        return ResponseEntity.ok(cliente);
    }

    @GetMapping
    public ResponseEntity<List<cliente>> listar() {
        return ResponseEntity.ok(clienteService.listarTodos());
    }
}
