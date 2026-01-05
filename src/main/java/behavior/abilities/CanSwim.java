package behavior.abilities;

import behavior.SwimBehavior;

public class CanSwim implements SwimBehavior {

    @Override
    public String swim(String name) {
        return name + " can swim!";
    }
}
