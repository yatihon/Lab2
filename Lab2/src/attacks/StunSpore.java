package attacks;

import ru.ifmo.se.pokemon.*;

public final class StunSpore extends StatusMove {

    public StunSpore() {
        super(Type.GRASS, 0, 75);
    }

    @Override
    protected void applyOppEffects(Pokemon opp) {
        Effect.paralyze(opp);
    }

    @Override
    protected String describe() {
        return "uses Stun Spore";
    }

}