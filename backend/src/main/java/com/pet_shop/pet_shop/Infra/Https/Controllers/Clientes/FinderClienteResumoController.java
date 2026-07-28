package com.pet_shop.pet_shop.Infra.Https.Controllers.Clientes;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pet_shop.pet_shop.App.Dto.Cliente.ClienteResumoResponseDTO;
import com.pet_shop.pet_shop.App.UseCase.Cliente.FinderClienteResumoUseCase;
import com.pet_shop.pet_shop.Infra.Https.Presentations.Clientes.ResponseClientes;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class FinderClienteResumoController {

    private FinderClienteResumoUseCase finderClienteResumoUseCase;

    public FinderClienteResumoController(FinderClienteResumoUseCase finderClienteResumoUseCase) {
        this.finderClienteResumoUseCase = finderClienteResumoUseCase;
    }

    private String getTelefone(List<String> telefones, int index) {
        return telefones.size() > index ? telefones.get(index) : null;
    }

    @GetMapping
    public ResponseEntity<List<ResponseClientes>> execute() {

        List<ClienteResumoResponseDTO> outputList = this.finderClienteResumoUseCase.findAll();

        List<ResponseClientes> response = outputList.stream()
                .map(cliente -> new ResponseClientes(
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

                ))
                .toList();

        return ResponseEntity.ok(response);
    }

}
