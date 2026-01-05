import bird.Penguin;
import bird.Sparrow;
import bird.exception.CannotFlyException;

public class Application {
    public static void main(String[] args) throws CannotFlyException {
        Sparrow sparrow = new Sparrow("Sparrow-Rico");

        Penguin penguin = new Penguin("Penguin-Alpha");
        System.out.println(penguin.fly());
    }
}
