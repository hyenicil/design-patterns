package example_1;

public class CoffeeFactory {

    public static Coffee CoffeeMake(String coffee) {
        if(coffee.equalsIgnoreCase("latte"))
            return new Latte();

        else if(coffee.equalsIgnoreCase("americano"))
            return new Americano();

        throw  new IllegalArgumentException();
    }
}
