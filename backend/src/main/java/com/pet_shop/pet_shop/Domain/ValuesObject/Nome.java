package com.pet_shop.pet_shop.Domain.ValuesObject;

public class Nome {

    private final String valor;

    public Nome(String valor) {
        this.valor = validar(valor);
    }

    private String validar(String valor) {

        if (valor == null || valor.trim().isBlank()) {
            throw new IllegalArgumentException(
                    "Nome obrigatório");
        }

        String nome = valor.trim()
                .replaceAll("\\s+", " ");

        if (nome.length() < 3) {
            throw new IllegalArgumentException(
                    "Nome deve possuir no mínimo 3 caracteres");
        }

        if (nome.length() > 100) {
            throw new IllegalArgumentException(
                    "Nome deve possuir no máximo 100 caracteres");
        }
        return valor;

    }

    public String getValor() {
        return valor;
    }
}