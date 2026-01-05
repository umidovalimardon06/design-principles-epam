package behavior.abilities;

import behavior.FlyBehavior;

public class CanFly implements FlyBehavior {
    @Override
    public String fly(String name) {
        return name + " can fly";
    }
}
