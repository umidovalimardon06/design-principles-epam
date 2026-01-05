package pancake;

public class BlueberryPancake implements  Pancake{
    @Override
    public void cook() {
        System.out.println("Blueberry is being cooked");
    }

    @Override
    public void takeToPlate() {
        System.out.println("Blueberry --> plating");
    }

    @Override
    public void serve() {
        System.out.println("Blueberries are now being served");
    }
}
