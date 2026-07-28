package com.pet_shop.pet_shop.Infra.Https.Controllers.Clientes;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pet_shop.pet_shop.App.Dto.Cliente.ClienteByCpfRequestDTO;
import com.pet_shop.pet_shop.App.Dto.Cliente.ClienteResumoResponseDTO;
import com.pet_shop.pet_shop.App.UseCase.Cliente.FinderClienteResumoByCpfUseCase;
import com.pet_shop.pet_shop.Infra.Https.Presentations.Clientes.ResponseClientes;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class FinderClienteResumoByCpfController {

    private FinderClienteResumoByCpfUseCase finderClienteByCpfUseCase;

    public FinderClienteResumoByCpfController(FinderClienteResumoByCpfUseCase finderClienteByCpfUseCase) {
        this.finderClienteByCpfUseCase = finderClienteByCpfUseCase;
    }

    private String getTelefone(List<String> telefones, int index) {
        return telefones.size() > index ? telefones.get(index) : null;
    }

    @GetMapping("/{cpf}")
    public ResponseEntity<ResponseClientes> execute(@PathVariable String cpf) {
        ClienteByCpfRequestDTO payolad = new ClienteByCpfRequestDTO(cpf);

        ClienteResumoResponseDTO cliente = this.finderClienteByCpfUseCase.find(payolad);

        ResponseClientes output = new ResponseClientes(
                cliente.cpf(),
                cliente.nome(),
                cliente.logradouro(),
                cliente.numero(),
                cliente.bairro(),
                cliente.cidade(),
                cliente.estado(),
                cliente.cep(),
                getTelefone(cliente.telefones(), 0),
                getTelefone(cliente.telefones(), 1),
                cliente.totalGasto()

        );
        return ResponseEntity.ok(output);
    }
}