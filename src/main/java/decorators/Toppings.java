package decorators;

import pizza.BasePizza;

public abstract class Toppings implements BasePizza{
    BasePizza pizza;
    public Toppings(BasePizza pizza) {
        this.pizza = pizza;
    }
}
