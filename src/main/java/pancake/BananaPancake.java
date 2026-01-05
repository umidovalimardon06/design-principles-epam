package pancake;

public class BananaPancake implements  Pancake{
    @Override
    public void cook() {
        System.out.println("Banana pancake is being cooked");
    }

    @Override
    public void takeToPlate() {
        System.out.println("Banana pancake --> plating");
    }

    @Override
    public void serve() {
        System.out.println("Banana pancakes are now being served");
    }
}
