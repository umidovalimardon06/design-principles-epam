import behavior.EatBehavior;
import behavior.FlyBehavior;
import behavior.SwimBehavior;

public class BetterBird {
    private String name;
    private FlyBehavior flyBehavior;
    private EatBehavior eatBehavior;
    private SwimBehavior swimBehavior;

    public BetterBird(String name,
                      FlyBehavior flyBehavior,
                      EatBehavior eatBehavior,
                      SwimBehavior swimBehavior) {
        this.name = name;
        this.flyBehavior = flyBehavior;
        this.eatBehavior = eatBehavior;
        this.swimBehavior = swimBehavior;
    }

    public String fly() {
        return flyBehavior.fly(this.name);
    }
    public String eat() {
        return eatBehavior.eat(this.name);
    }
    public String swim() {
        return swimBehavior.swim(this.name);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFlyBehavior(FlyBehavior flyBehavior) {
        this.flyBehavior = flyBehavior;
    }

    public void setEatBehavior(EatBehavior eatBehavior) {
        this.eatBehavior = eatBehavior;
    }

    public void setSwimBehavior(SwimBehavior swimBehavior) {
        this.swimBehavior = swimBehavior;
    }
}
