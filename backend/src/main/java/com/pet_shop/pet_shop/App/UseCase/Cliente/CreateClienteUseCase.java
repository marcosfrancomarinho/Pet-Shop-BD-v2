package com.pet_shop.pet_shop.App.UseCase.Cliente;

import com.pet_shop.pet_shop.App.Dto.Cliente.ClienteRequestDTO;
import com.pet_shop.pet_shop.App.Dto.Cliente.ClienteResponseDTO;
import com.pet_shop.pet_shop.Domain.Entitiies.Cliente;
import com.pet_shop.pet_shop.Domain.Repositories.ClienteSaver;
import com.pet_shop.pet_shop.Domain.ValuesObject.Cpf;
import com.pet_shop.pet_shop.Domain.ValuesObject.Endereco;
import com.pet_shop.pet_shop.Domain.ValuesObject.Nome;
import com.pet_shop.pet_shop.Domain.ValuesObject.Telefone;

public class CreateClienteUseCase {
    private ClienteSaver clienteSaver;

    public CreateClienteUseCase(ClienteSaver clienteSaver) {
        this.clienteSaver = clienteSaver;
    }

    public ClienteResponseDTO create(ClienteRequestDTO input) {
        Cpf cpf = new Cpf(input.cpf());
        Nome nome = new Nome(input.nome());
        Endereco endereco = new Endereco(
                input.logradouro(),
                input.numero(),
                input.bairro(),
                input.cidade(),
                input.estado(),
                input.cep());

        Cliente cliente = new Cliente(cpf, nome, endereco);

        for (String telefone : input.telefones()) {
            if (telefone != null) {
                cliente.adicionarTelefone(new Telefone(telefone));
            }

        }
        cliente.verificarTelefonesObrigatorios();

        this.clienteSaver.save(cliente);

        return new ClienteResponseDTO(cliente.getCpf(), cliente.getNome(), cliente.getDataCadastro());
    }

}