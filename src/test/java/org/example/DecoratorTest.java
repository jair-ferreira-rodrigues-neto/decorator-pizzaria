package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DecoratorTest {

    @Test
    public void testPizzaSimples() {
        Pizza pizza = new PizzaMassaTradicional();

        assertEquals("Pizza de Massa Tradicional", pizza.getDescricao());
        assertEquals(20.00, pizza.getPreco());
    }

    @Test
    public void testPizzaComUmAdicional() {
        Pizza pizza = new PizzaMassaTradicional();
        pizza = new AdicionalQueijo(pizza);

        assertEquals("Pizza de Massa Tradicional, Extra Queijo", pizza.getDescricao());
        assertEquals(25.00, pizza.getPreco());
    }

    @Test
    public void testPizzaComVariosAdicionais() {
        Pizza pizza = new PizzaMassaTradicional();
        pizza = new AdicionalQueijo(pizza);
        pizza = new AdicionalBordaRecheada(pizza);

        assertEquals("Pizza de Massa Tradicional, Extra Queijo, Borda Recheada de Catupiry", pizza.getDescricao());
        assertEquals(33.50, pizza.getPreco());
    }
}