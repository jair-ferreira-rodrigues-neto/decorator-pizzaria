package org.example;

public class AdicionalBordaRecheada extends PizzaDecorator {
    public AdicionalBordaRecheada(Pizza pizzaBase) {
        super(pizzaBase);
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + ", Borda Recheada de Catupiry";
    }

    @Override
    public double getPreco() {
        return super.getPreco() + 8.50;
    }
}