package bird;

import bird.exception.CannotFlyException;

public class Penguin extends Bird {
    public Penguin(String name) {
        super(name);
    }

    @Override
    public String fly() throws CannotFlyException {
        throw new CannotFlyException(this.name + " cannot fly");
    }

}
