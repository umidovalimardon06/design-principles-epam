package behavior.abilities;

import behavior.EatBehavior;

public class CanEat implements EatBehavior {
    @Override
    public String eat(String name) {
        return name + " can eat";
    }
}
