package com.pet_shop.pet_shop.Domain.ValuesObject;

import java.math.BigDecimal;

public class TotalGasto {

    private BigDecimal valor;

    public TotalGasto(BigDecimal valor) {
        validar(valor);
        this.valor = valor;
    }

    public TotalGasto adicionar(BigDecimal valor) {
        validar(valor);
        return new TotalGasto(this.valor.add(valor));
    }

    private void validar(BigDecimal valor) {

        if (valor == null) {
            throw new IllegalArgumentException("Valor obrigatório");
        }

        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Valor não pode ser negativo");
        }
    }

    public BigDecimal getValor() {
        return valor;
    }
}