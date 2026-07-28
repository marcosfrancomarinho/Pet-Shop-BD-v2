package com.pet_shop.pet_shop.Domain.Entitiies;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.pet_shop.pet_shop.Domain.ValuesObject.Cpf;
import com.pet_shop.pet_shop.Domain.ValuesObject.Endereco;
import com.pet_shop.pet_shop.Domain.ValuesObject.Nome;
import com.pet_shop.pet_shop.Domain.ValuesObject.Telefone;

public class Cliente {

    private Cpf cpf;
    private Nome nome;
    private Endereco endereco;
    private List<Telefone> telefones;
    private LocalDateTime dataCadastro;

    public Cliente(
            Cpf cpf,
            Nome nome,
            Endereco endereco) {

        this.cpf = cpf;
        this.nome = nome;
        this.endereco = endereco;
        this.telefones = new ArrayList<>();
        this.dataCadastro = LocalDateTime.now();
    }

    public String getCpf() {
        return cpf.getValor();
    }

    public String getNome() {
        return nome.getValor();
    }

    public String getLogradouro() {
        return endereco.getLogradouro();
    }

    public String getNumero() {
        return endereco.getNumero();
    }

    public String getBairro() {
        return endereco.getBairro();
    }

    public String getCidade() {
        return endereco.getCidade();
    }

    public String getEstado() {
        return endereco.getEstado();
    }

    public String getCep() {
        return endereco.getCep();
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void verificarTelefonesObrigatorios() {
        if (this.telefones.isEmpty()) {
            throw new IllegalStateException("O cliente deve possuir pelo menos um telefone cadastrado");
        }
    }

    public void adicionarTelefone(Telefone telefone) {

        if (this.telefones.size() >= 2) {
            throw new IllegalArgumentException(
                    "O cliente pode possuir no máximo dois telefones cadastrados");
        }
        if (telefone != null) {
            this.telefones.add(telefone);
        }
    }

    public List<String> getTelefones() {
        return this.telefones.stream().map(telefone -> telefone.getValor()).toList();
    }
}