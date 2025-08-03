package com.samara.clientes.factory;

import com.samara.clientes.exception.cepNaoEncontradoException;
import com.samara.clientes.model.endereco;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ViaCepEnderecoFactory implements enderecoFactory {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public endereco criarEndereco(String cep) {
        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        ResponseEntity<endereco> response = restTemplate.getForEntity(url, endereco.class);

        endereco endereco = response.getBody();

        if (endereco == null || endereco.getCep() == null) {
            throw new cepNaoEncontradoException("CEP não encontrado: " + cep);
        }

        return endereco;
    }
}
