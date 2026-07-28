package com.pet_shop.pet_shop.Infra.Https.Controllers.Clientes;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pet_shop.pet_shop.App.Dto.Cliente.ClienteRequestDTO;
import com.pet_shop.pet_shop.App.Dto.Cliente.ClienteResponseDTO;
import com.pet_shop.pet_shop.App.UseCase.Cliente.CreateClienteUseCase;
import com.pet_shop.pet_shop.Infra.Https.Presentations.Clientes.PyaloadClientes;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class CreateClienteController {
    private CreateClienteUseCase createClienteUseCase;

    public CreateClienteController(CreateClienteUseCase createClienteUseCase) {
        this.createClienteUseCase = createClienteUseCase;
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> execute(@RequestBody PyaloadClientes payload) {
        List<String> telefones = new ArrayList<>();

        telefones.add(payload.telefone1());
        telefones.add(payload.telefone2());

        ClienteRequestDTO cliente = new ClienteRequestDTO(
                payload.cpf(),
                payload.nome(),
                payload.logradouro(),
                payload.numero(),
                payload.bairro(),
                payload.cidade(),
                payload.estado(),
                payload.cep(),
                telefones);

        ClienteResponseDTO output = this.createClienteUseCase.create(cliente);

        return ResponseEntity.ok(output);
    }

}
