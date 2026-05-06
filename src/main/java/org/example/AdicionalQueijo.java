package org.example;

public class AdicionalQueijo extends PizzaDecorator {
    public AdicionalQueijo(Pizza pizzaBase) {
        super(pizzaBase);
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + ", Extra Queijo";
    }

    @Override
    public double getPreco() {
        return super.getPreco() + 5.00;
    }
}