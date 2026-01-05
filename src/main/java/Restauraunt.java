import factory.PancakeFactory;
import pancake.Pancake;

public class Restauraunt {
    public static void orderPancake(String[] args) {

        ///  varying part - delegated to factory:
        Pancake bananaPancake = PancakeFactory.createPancake("banana");

        ///  constant part - same for all pancakes:
        bananaPancake.cook();
        bananaPancake.takeToPlate();
        bananaPancake.serve();

    }
}
