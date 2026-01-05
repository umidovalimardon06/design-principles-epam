package pancake;

public class Chocolate implements  Pancake{
    @Override
    public void cook() {
        System.out.println("Chocolate is being cooked");
    }

    @Override
    public void takeToPlate() {
        System.out.println("Chocolate --> plating");
    }

    @Override
    public void serve() {
        System.out.println("Chocolate are now being served");
    }
}
