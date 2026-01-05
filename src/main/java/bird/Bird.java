package bird;

import bird.exception.CannotFlyException;

public class Bird {
    protected String name;

    public Bird(String name) {
        this.name = name;
    }

    public String fly() throws IllegalAccessException, CannotFlyException {
        return this.name + " is flying";
    }

    public String eat() {
        return this.name + " is eating";
    }

}
