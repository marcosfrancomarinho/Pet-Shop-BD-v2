package com.pet_shop.pet_shop.App.Dto.Cliente;

import java.time.LocalDateTime;

public record ClienteResponseDTO(
        String cpf,
        String nome,
        LocalDateTime dataCadastro) {
}