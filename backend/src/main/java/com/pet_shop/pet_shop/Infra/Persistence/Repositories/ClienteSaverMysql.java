package com.pet_shop.pet_shop.Infra.Persistence.Repositories;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import com.pet_shop.pet_shop.Domain.Entitiies.Cliente;
import com.pet_shop.pet_shop.Domain.Repositories.ClienteSaver;;

public class ClienteSaverMysql implements ClienteSaver {
    private JdbcTemplate jdbcTemplate;

    public ClienteSaverMysql(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private String getPhone(List<String> telefones, int index) {
        return telefones.size() > index ? telefones.get(index) : null;
    }

    @Override
    public void save(Cliente cliente) {
        String sql = """
                    INSERT INTO Cliente
                    (
                        cpf,
                        nome,
                        logradouro,
                        numero,
                        bairro,
                        cidade,
                        estado,
                        cep,
                        telefone1,
                        telefone2
                    )
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                cliente.getCpf(),
                cliente.getNome(),
                cliente.getLogradouro(),
                cliente.getNumero(),
                cliente.getBairro(),
                cliente.getCidade(),
                cliente.getEstado(),
                cliente.getCep(),
                this.getPhone(cliente.getTelefones(), 0),
                this.getPhone(cliente.getTelefones(), 1));
    }

}
