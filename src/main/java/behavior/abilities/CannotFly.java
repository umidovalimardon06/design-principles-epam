package behavior.abilities;

import behavior.FlyBehavior;

public class CannotFly implements FlyBehavior {
    @Override
    public String fly(String name) {
        return name + " cannot fly";
    }
}
