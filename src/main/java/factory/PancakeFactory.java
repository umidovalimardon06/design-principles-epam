package factory;

import pancake.BananaPancake;
import pancake.BlueberryPancake;
import pancake.Chocolate;
import pancake.Pancake;

public class PancakeFactory {
    public static Pancake createPancake(String type) {
        return switch (type.toLowerCase()) {
            case "blueberry" -> new BlueberryPancake();
            case "chocolate" -> new Chocolate();
            case "banana" -> new BananaPancake();
            default -> throw new IllegalArgumentException("Unknown pancake type: " + type);
        };
    }
}
