import behavior.abilities.CanEat;
import behavior.abilities.CanFly;
import behavior.abilities.CannotSwim;

public class Application {
    public static void main(String[] args) {
        BetterBird sparrow = new BetterBird("Sparrow-Rico",
                new CanFly(),
                new CanEat(),
                new CannotSwim()
        );

        System.out.println(sparrow.fly());
        System.out.println(sparrow.eat());
        System.out.println(sparrow.swim());


    }
}
