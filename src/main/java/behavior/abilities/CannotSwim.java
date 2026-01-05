package behavior.abilities;

import behavior.SwimBehavior;

public class CannotSwim implements SwimBehavior {
    @Override
    public String swim(String name) {
        return name + " cannot swim";
    }
}
