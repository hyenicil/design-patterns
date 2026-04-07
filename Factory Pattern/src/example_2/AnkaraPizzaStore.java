package example_2;

public class AnkaraPizzaStore extends PizzaStore{
    @Override
    protected Pizza createPizza(String pizza) {
        if(pizza.equalsIgnoreCase("Margherita"))
            return new ThickCrustMargherita();

        throw new IllegalArgumentException();
    }
}
