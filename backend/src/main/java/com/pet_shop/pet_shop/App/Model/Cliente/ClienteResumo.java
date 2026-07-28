package com.pet_shop.pet_shop.App.Model.Cliente;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.pet_shop.pet_shop.Domain.Entitiies.Cliente;
import com.pet_shop.pet_shop.Domain.ValuesObject.Telefone;
import com.pet_shop.pet_shop.Domain.ValuesObject.TotalGasto;

public class ClienteResumo {
    private Cliente cliente;
    private TotalGasto totalGasto;

    public ClienteResumo(Cliente cliente) {
        this.cliente = cliente;
        this.totalGasto = new TotalGasto(BigDecimal.ZERO);
    }

    public void adicionarGasto(BigDecimal valor) {
        this.totalGasto = this.totalGasto.adicionar(valor);
    }

    public BigDecimal getTotalGasto() {
        return totalGasto.getValor();
    }

    public String getCpf() {
        return cliente.getCpf();
    }

    public String getNome() {
        return cliente.getNome();
    }

    public String getLogradouro() {
        return cliente.getLogradouro();
    }

    public String getNumero() {
        return cliente.getNumero();
    }

    public String getBairro() {
        return cliente.getBairro();
    }

    public String getCidade() {
        return cliente.getCidade();
    }

    public String getEstado() {
        return cliente.getEstado();
    }

    public String getCep() {
        return cliente.getCep();
    }

    public LocalDateTime getDataCadastro() {
        return cliente.getDataCadastro();
    }

    public void adicionarTelefone(Telefone telefone) {

        cliente.adicionarTelefone(telefone);
    }

    public List<String> getTelefones() {
        return this.cliente.getTelefones();
    }

}
