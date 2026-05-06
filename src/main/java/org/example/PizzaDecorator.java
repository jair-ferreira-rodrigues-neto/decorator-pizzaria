package org.example;

public abstract class PizzaDecorator implements Pizza {
    protected Pizza pizzaEmbrulhada;

    public PizzaDecorator(Pizza pizzaBase) {
        this.pizzaEmbrulhada = pizzaBase;
    }

    @Override
    public String getDescricao() {
        return pizzaEmbrulhada.getDescricao();
    }

    @Override
    public double getPreco() {
        return pizzaEmbrulhada.getPreco();
    }
}