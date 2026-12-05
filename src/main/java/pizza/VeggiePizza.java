package pizza;

public class VeggiePizza implements BasePizza {
    @Override
    public String getDescription() {
        return "Veggie Pizza";
    }
    @Override
    public double getCost() {
        return 200;
    }
}
