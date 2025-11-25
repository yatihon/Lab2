package attacks;

import ru.ifmo.se.pokemon.*;

public final class Scald extends SpecialMove {

    public Scald() {
        super(Type.WATER, 80, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon opp) {
        if (Math.random() < 0.3) {
            Effect.burn(opp);
        }
    }

    @Override
    protected String describe() {
        return "uses Scald";
    }

}