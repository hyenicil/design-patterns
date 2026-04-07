package example_2;


public class ThinCrustMargherita implements Pizza {

    public final static String THIN_CRUST_MARGHERITA = "Thin-Crust Margherita";

    @Override
    public void make() {
        System.out.printf("%s is being prepared.\n", THIN_CRUST_MARGHERITA);
    }

    @Override
    public void baking() {
        System.out.printf("%s is baking.\n", THIN_CRUST_MARGHERITA);
    }

    @Override
    public void cutting() {
        System.out.printf("%s is being sliced.\n", THIN_CRUST_MARGHERITA);
    }

    @Override
    public void pack() {
        System.out.printf("%s is being packaged.\n", THIN_CRUST_MARGHERITA);
    }
}
