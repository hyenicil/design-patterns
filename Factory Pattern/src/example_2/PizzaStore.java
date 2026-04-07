package example_2;

public abstract class PizzaStore {
    protected abstract Pizza createPizza(String pizza);

    public Pizza order (String pi) {
        Pizza pizza = createPizza(pi);
        pizza.make();
        pizza.baking();
        pizza.cutting();
        pizza.pack();

        return pizza;
    }
}
