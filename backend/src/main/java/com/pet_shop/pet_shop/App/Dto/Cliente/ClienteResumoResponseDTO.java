package com.pet_shop.pet_shop.App.Dto.Cliente;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record ClienteResumoResponseDTO(
                String cpf,
                String nome,
                LocalDateTime dataCadastro,
                String logradouro,
                String numero,
                String bairro,
                String cidade,
                String estado,
                String cep,
                List<String> telefones,
                BigDecimal totalGasto) {
}
