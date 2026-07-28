package com.pet_shop.pet_shop.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pet_shop.pet_shop.DTO.ClienteRequestDTO; // IMPORTAR
import com.pet_shop.pet_shop.DTO.ClienteResponseDTO;
import com.pet_shop.pet_shop.Model.Cliente;
import com.pet_shop.pet_shop.Repository.ClienteRepository;
import com.pet_shop.pet_shop.exception.ResourceNotFoundException;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<ClienteResponseDTO> buscarClientesPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O termo de busca não pode ser vazio.");
        }
        return clienteRepository.findByNomeContaining(nome);
    }

    public ClienteResponseDTO updateCliente(String cpf, ClienteRequestDTO clienteDTO) {
        Cliente clienteExistente = clienteRepository.findByCpf(cpf);
        if (clienteExistente == null) {
            throw new ResourceNotFoundException(
                    "Não é possível atualizar. Cliente com CPF '" + cpf + "' não encontrado.");
        }

        clienteExistente.setNome(clienteDTO.getNome());
        clienteExistente.setLogradouro(clienteDTO.getLogradouro());
        clienteExistente.setNumero(clienteDTO.getNumero());
        clienteExistente.setBairro(clienteDTO.getBairro());
        clienteExistente.setCidade(clienteDTO.getCidade());
        clienteExistente.setEstado(clienteDTO.getEstado());
        clienteExistente.setCep(clienteDTO.getCep());
        clienteExistente.setTelefone1(clienteDTO.getTelefone1());
        clienteExistente.setTelefone2(clienteDTO.getTelefone2());

        clienteRepository.update(clienteExistente);
        return new ClienteResponseDTO(clienteExistente);
    }

    public void deleteCliente(String cpf) {
        Cliente cliente = clienteRepository.findByCpf(cpf);
        if (cliente == null) {
            throw new ResourceNotFoundException(
                    "Não é possível deletar. Cliente com CPF '" + cpf + "' não encontrado.");
        }
        try {
            clienteRepository.deleteByCpf(cpf);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Não é possível excluir o cliente pois existem vendas associadas a ele. Exclua primeiro as vendas relacionadas.",
                    e);
        }
    }
}