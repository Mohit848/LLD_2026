package decorators;

import pizza.BasePizza;

public class Corns extends Toppings {

    public Corns(BasePizza pizza) {
        super(pizza);
        System.out.println("Corns added to  " + pizza.getDescription());
    }

    @Override
    public String getDescription(){
        return pizza.getDescription() + " Corns";
    }

    @Override
    public double getCost(){
        return pizza.getCost() + 40;
    }
}
