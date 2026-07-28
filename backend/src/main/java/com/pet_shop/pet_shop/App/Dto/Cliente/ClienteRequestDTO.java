package com.pet_shop.pet_shop.App.Dto.Cliente;

import java.util.List;

public record ClienteRequestDTO(
        String cpf,
        String nome,
        String logradouro,
        String numero,
        String bairro,
        String cidade,
        String estado,
        String cep,
        List<String> telefones) {
}
