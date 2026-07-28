package com.pet_shop.pet_shop.App.UseCase.Cliente;

import java.util.Optional;

import com.pet_shop.pet_shop.App.Dto.Cliente.ClienteByCpfRequestDTO;
import com.pet_shop.pet_shop.App.Dto.Cliente.ClienteResumoResponseDTO;
import com.pet_shop.pet_shop.App.Exceptions.Cliente.ClienteNaoEncontradoException;
import com.pet_shop.pet_shop.App.Gateway.Cliente.FinderClienteResumoByCpf;
import com.pet_shop.pet_shop.App.Model.Cliente.ClienteResumo;
import com.pet_shop.pet_shop.Domain.ValuesObject.Cpf;

public class FinderClienteResumoByCpfUseCase {
    private FinderClienteResumoByCpf finderClienteResumoByCpf;

    public FinderClienteResumoByCpfUseCase(FinderClienteResumoByCpf finderClienteResumoByCpf) {
        this.finderClienteResumoByCpf = finderClienteResumoByCpf;
    }

    public ClienteResumoResponseDTO find(ClienteByCpfRequestDTO input) {
        Cpf cpf = new Cpf(input.CPF());

        Optional<ClienteResumo> clienteResumo = this.finderClienteResumoByCpf.findByCpf(cpf);

        if (clienteResumo.isEmpty()) {
            throw new ClienteNaoEncontradoException();
        }

        return clienteResumo.map(cliente -> {
            return new ClienteResumoResponseDTO(
                    cliente.getCpf(),
                    cliente.getNome(),
                    cliente.getDataCadastro(),
                    cliente.getLogradouro(),
                    cliente.getNumero(),
                    cliente.getBairro(),
                    cliente.getCidade(),
                    cliente.getEstado(),
                    cliente.getCep(),
                    cliente.getTelefones(),
                    cliente.getTotalGasto());
        }).orElseThrow();
    }
}
