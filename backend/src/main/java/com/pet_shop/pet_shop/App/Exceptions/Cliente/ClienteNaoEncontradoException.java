package com.pet_shop.pet_shop.App.Exceptions.Cliente;

public class ClienteNaoEncontradoException extends RuntimeException {

    public ClienteNaoEncontradoException() {
        super("Não foi possível localizar um cliente com o CPF informado.");
    }

}