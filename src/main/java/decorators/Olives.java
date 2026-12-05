package decorators;

import pizza.BasePizza;

public class Olives extends Toppings {
    public Olives(BasePizza pizza) {
        super(pizza);
        System.out.println("Olives added to  " + pizza.getDescription());
    }

    @Override
    public String getDescription(){
        return pizza.getDescription() + " + Olives";
    }

    @Override
    public double getCost(){
        return pizza.getCost() + 20;
    }
}
