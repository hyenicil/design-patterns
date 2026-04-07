package example_2;

public class ThickCrustMargherita implements Pizza{

    public final static String THICK_CRUST_MARGHERITA = "Thick-Crust Margherita";

    @Override
    public void make() {
        System.out.printf("%s is being prepared.\n", THICK_CRUST_MARGHERITA);
    }

    @Override
    public void baking() {
        System.out.printf("%s is baking.\n", THICK_CRUST_MARGHERITA);
    }

    @Override
    public void cutting() {
        System.out.printf("%s is being sliced.\n", THICK_CRUST_MARGHERITA);
    }

    @Override
    public void pack() {
        System.out.printf("%s is being packaged.\n", THICK_CRUST_MARGHERITA);
    }
}
