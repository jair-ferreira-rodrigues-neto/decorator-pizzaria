package org.example;

public class PizzaMassaTradicional implements Pizza {
    @Override
    public String getDescricao() {
        return "Pizza de Massa Tradicional";
    }

    @Override
    public double getPreco() {
        return 20.00;
    }
}