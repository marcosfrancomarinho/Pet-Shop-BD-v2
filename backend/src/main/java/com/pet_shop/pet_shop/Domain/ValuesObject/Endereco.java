package com.pet_shop.pet_shop.Domain.ValuesObject;

public class Endereco {

    private String logradouro;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

    public Endereco(
            String logradouro,
            String numero,
            String bairro,
            String cidade,
            String estado,
            String cep) {

        validar(
                logradouro,
                numero,
                bairro,
                cidade,
                estado,
                cep);

        this.logradouro = logradouro.trim();
        this.numero = numero.trim();
        this.bairro = bairro.trim();
        this.cidade = cidade.trim();
        this.estado = estado.trim().toUpperCase();
        this.cep = cep.trim();
    }

    private void validar(
            String logradouro,
            String numero,
            String bairro,
            String cidade,
            String estado,
            String cep) {

        if (logradouro == null || logradouro.trim().isBlank()) {
            throw new IllegalArgumentException("Logradouro obrigatório");
        }

        if (numero == null || numero.trim().isBlank()) {
            throw new IllegalArgumentException("Número obrigatório");
        }

        if (bairro == null || bairro.trim().isBlank()) {
            throw new IllegalArgumentException("Bairro obrigatório");
        }

        if (cidade == null || cidade.trim().isBlank()) {
            throw new IllegalArgumentException("Cidade obrigatória");
        }

        if (estado == null || estado.trim().length() != 2) {
            throw new IllegalArgumentException("Estado inválido");
        }

        if (cep == null || !cep.trim().matches("\\d{5}-?\\d{3}")) {
            throw new IllegalArgumentException("CEP inválido");
        }
    }

    public String getLogradouro() {
        return logradouro;
    }

    public String getNumero() {
        return numero;
    }

    public String getBairro() {
        return bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    public String getCep() {
        return cep;
    }
}