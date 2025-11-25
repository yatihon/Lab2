package attacks;

import ru.ifmo.se.pokemon.*;

public final class NightSlash extends PhysicalMove {

    public NightSlash() {
        super(Type.DARK, 70, 100);
    }

    @Override
    protected double calcCriticalHit(Pokemon attacker, Pokemon defender) {
        if (Math.random() < 1f / 8f) {
            return 1.5;
        }
        return 1.0;
    }

    @Override
    protected String describe() {
        return "uses Night Slash";
    }

}
