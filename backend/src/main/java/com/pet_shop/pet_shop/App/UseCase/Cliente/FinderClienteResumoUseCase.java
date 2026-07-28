package com.pet_shop.pet_shop.App.UseCase.Cliente;

import java.util.List;

import com.pet_shop.pet_shop.App.Dto.Cliente.ClienteResumoResponseDTO;
import com.pet_shop.pet_shop.App.Gateway.Cliente.FinderClienteResumo;
import com.pet_shop.pet_shop.App.Model.Cliente.ClienteResumo;



public class FinderClienteResumoUseCase {
    private FinderClienteResumo finderClienteResumo;

    public FinderClienteResumoUseCase(FinderClienteResumo finderClienteResumo) {
        this.finderClienteResumo = finderClienteResumo;
    }

    public List<ClienteResumoResponseDTO> findAll() {
        List<ClienteResumo> clienteResumos = this.finderClienteResumo.findAll();

        return clienteResumos.stream().map(cliente -> new ClienteResumoResponseDTO(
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
                cliente.getTotalGasto()))
                .toList();

    }
}
