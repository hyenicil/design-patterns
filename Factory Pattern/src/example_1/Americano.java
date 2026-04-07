package example_1;

public class Americano implements Coffee{
    @Override
    public void make() {
        System.out.println("Americano is ready.");
    }
}
