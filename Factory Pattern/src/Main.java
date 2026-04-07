import example_1.Coffee;
import example_1.CoffeeFactory;

public class Main {

    public static void main(String[] args) {

        Coffee coffee = CoffeeFactory.CoffeeMake("americano");
        coffee.make();
    }
}