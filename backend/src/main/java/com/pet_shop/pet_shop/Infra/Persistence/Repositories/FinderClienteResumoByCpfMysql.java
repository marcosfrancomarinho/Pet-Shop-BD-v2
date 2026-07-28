package com.pet_shop.pet_shop.Infra.Persistence.Repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;

import com.pet_shop.pet_shop.App.Gateway.Cliente.FinderClienteResumoByCpf;
import com.pet_shop.pet_shop.App.Model.Cliente.ClienteResumo;
import com.pet_shop.pet_shop.Domain.Entitiies.Cliente;
import com.pet_shop.pet_shop.Domain.ValuesObject.Cpf;
import com.pet_shop.pet_shop.Domain.ValuesObject.Endereco;
import com.pet_shop.pet_shop.Domain.ValuesObject.Nome;
import com.pet_shop.pet_shop.Domain.ValuesObject.Telefone;

public class FinderClienteResumoByCpfMysql implements FinderClienteResumoByCpf {
    private JdbcTemplate jdbcTemplate;

    public FinderClienteResumoByCpfMysql(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static Telefone getTelefone(String valor) {
        return (valor != null) ? new Telefone(valor) : null;
    }

    @Override
    public Optional<ClienteResumo> findByCpf(Cpf cpf) {
        String sql = """
                    SELECT
                        cpf,
                        nome,
                        logradouro,
                        numero,
                        bairro,
                        cidade,
                        estado,
                        cep,
                        telefone1,
                        telefone2,
                        FN_TotalGastoCliente(cpf) AS total_gasto
                    FROM Cliente WHERE cpf = ?
                """;

        List<ClienteResumo> clientes = this.jdbcTemplate.query(sql, (rs, rowNum) -> {

            Cpf CPF = new Cpf(rs.getString("cpf"));

            Nome nome = new Nome(rs.getString("nome"));

            Endereco endereco = new Endereco(
                    rs.getString("logradouro"),
                    rs.getString("numero"),
                    rs.getString("bairro"),
                    rs.getString("cidade"),
                    rs.getString("estado"),
                    rs.getString("cep"));

            Cliente cliente = new Cliente(CPF, nome, endereco);

            Telefone telefone1 = getTelefone(rs.getString("telefone1"));
            Telefone telefone2 = getTelefone(rs.getString("telefone2"));

            cliente.adicionarTelefone(telefone1);
            cliente.adicionarTelefone(telefone2);

            ClienteResumo clienteResumo = new ClienteResumo(cliente);

            clienteResumo.adicionarGasto(rs.getBigDecimal("total_gasto"));

            return clienteResumo;

        }, cpf.getValor());

        return clientes.stream().findFirst();
    }

}
