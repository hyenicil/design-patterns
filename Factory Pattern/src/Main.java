import example_1.Coffee;
import example_1.CoffeeFactory;
import example_2.AnkaraPizzaStore;
import example_2.IstanbulPizzaStore;
import example_2.PizzaStore;

public class Main {

    public static void main(String[] args) {

        //Coffee coffee = CoffeeFactory.CoffeeMake("americano");
        //coffee.make();

        PizzaStore istanbulPizzaStore = new IstanbulPizzaStore();
        istanbulPizzaStore.order("MARGHERITA");
        System.out.println("==========================");
        PizzaStore ankaraPizzaStore = new AnkaraPizzaStore();
        ankaraPizzaStore.order("MARGHERITA");
    }
}