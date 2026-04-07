package example_2;

public class IstanbulPizzaStore extends PizzaStore {

    @Override
    protected Pizza createPizza(String pizza) {
        if(pizza.equalsIgnoreCase("Margherita"))
            return new ThinCrustMargherita();

        throw new IllegalArgumentException();
    }
}
