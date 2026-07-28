package com.pet_shop.pet_shop.Infra.Https.Presentations.Clientes;

import java.math.BigDecimal;

public record ResponseClientes(
                String cpf,
                String nome,
                String logradouro,
                String numero,
                String bairro,
                String cidade,
                String estado,
                String cep,
                String telefone1,
                String telefone2,
                BigDecimal totalGasto) {
}
