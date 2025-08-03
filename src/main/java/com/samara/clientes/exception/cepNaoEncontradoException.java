package com.samara.clientes.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class cepNaoEncontradoException extends RuntimeException {
    public cepNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
