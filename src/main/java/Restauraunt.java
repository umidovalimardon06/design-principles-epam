//import factory.PancakeFactory;
import pancake.BananaPancake;
import pancake.BlueberryPancake;
import pancake.Chocolate;
import pancake.Pancake;

public class Restauraunt {
    public static void orderPancake(String type) throws IllegalAccessException {

        Pancake pancake;

        ///  varying part - no delegation(this is the issue):
        if (type.equals("blueberry")) {
            pancake = new BlueberryPancake();
        } else if (type.equals("chocolate")) {
            pancake = new Chocolate();
        } else if (type.equals("banana")) {
            pancake = new BananaPancake();
        } else {
            throw new IllegalAccessException("Unknown type: "+type);
        }


        ///  constant part - same for all pancakes:
        pancake.cook();
        pancake.takeToPlate();
        pancake.serve();

    }
}
