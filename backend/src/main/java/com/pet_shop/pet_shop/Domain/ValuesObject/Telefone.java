package com.pet_shop.pet_shop.Domain.ValuesObject;

public class Telefone {

    private String valor;

    public Telefone(String valor) {
        this.valor = validar(valor);
    }

    private String validar(String valor) {
        if (valor == null || valor.trim().isBlank()) {
            throw new IllegalArgumentException("Telefone obrigatório");
        }
        String somenteNumeros = valor.replaceAll("\\D", "");
        if (somenteNumeros.length() < 10 || somenteNumeros.length() > 11) {
            throw new IllegalArgumentException(
                    "Telefone inválido");
        }
        return somenteNumeros;
    }

    public String getValor() {
        return valor;
    }
}