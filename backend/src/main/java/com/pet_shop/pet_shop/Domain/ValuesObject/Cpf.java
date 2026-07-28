package com.pet_shop.pet_shop.Domain.ValuesObject;

public class Cpf {

    private final String valor;

    public Cpf(String valor) {
        this.valor = validar(valor);
    }

    private String validar(String valor) {

        if (valor == null || valor.trim().isBlank()) {
            throw new IllegalArgumentException(
                    "CPF obrigatório");
        }

        String cpf = valor.replaceAll("\\D", "");

        if (cpf.length() != 11) {
            throw new IllegalArgumentException(
                    "CPF deve possuir 11 dígitos");
        }

        if (cpf.matches("(\\d)\\1{10}")) {
            throw new IllegalArgumentException(
                    "CPF inválido");
        }

        if (!validarDigitos(cpf)) {
            throw new IllegalArgumentException(
                    "CPF inválido");
        }
        return cpf;
    }

    private boolean validarDigitos(String cpf) {

        int soma = 0;

        for (int i = 0; i < 9; i++) {
            soma += Character.getNumericValue(cpf.charAt(i)) * (10 - i);
        }

        int primeiroDigito = (soma * 10) % 11;

        if (primeiroDigito == 10) {
            primeiroDigito = 0;
        }

        if (primeiroDigito != Character.getNumericValue(cpf.charAt(9))) {
            return false;
        }

        soma = 0;

        for (int i = 0; i < 10; i++) {
            soma += Character.getNumericValue(cpf.charAt(i)) * (11 - i);
        }

        int segundoDigito = (soma * 10) % 11;

        if (segundoDigito == 10) {
            segundoDigito = 0;
        }

        return segundoDigito == Character.getNumericValue(cpf.charAt(10));
    }

    public String getValor() {
        return valor;
    }
}