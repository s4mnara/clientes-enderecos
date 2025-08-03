package com.samara.clientes.factory;

import com.samara.clientes.model.endereco;

public interface enderecoFactory {
    endereco criarEndereco(String cep);
}
