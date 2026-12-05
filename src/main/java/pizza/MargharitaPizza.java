package pizza;

public class MargharitaPizza implements BasePizza {
    @Override
    public String getDescription() {
        return "Margharita Pizza";
    }

    @Override
    public double getCost() {
        return 150;
    }
}
