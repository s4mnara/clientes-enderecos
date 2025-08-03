package com.samara.clientes.repository;

import com.samara.clientes.model.cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface clienteRepository extends JpaRepository<cliente, Long> {}
