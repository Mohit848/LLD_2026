package decorators;

import pizza.BasePizza;

public class Jalepino extends Toppings{
    public Jalepino(BasePizza pizza) {
        super(pizza);
        System.out.println("Jalepino added to  " + pizza.getDescription());
    }

    @Override
    public String getDescription(){
        return pizza.getDescription() + " + Jalepino";
    }

    @Override
    public double getCost(){
        return pizza.getCost() + 30;
    }
}
