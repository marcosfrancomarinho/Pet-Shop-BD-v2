package com.pet_shop.pet_shop.App.Gateway.Cliente;

import java.util.Optional;

import com.pet_shop.pet_shop.App.Model.Cliente.ClienteResumo;
import com.pet_shop.pet_shop.Domain.ValuesObject.Cpf;

public interface FinderClienteResumoByCpf {
    Optional<ClienteResumo> findByCpf(Cpf cpf);

}
