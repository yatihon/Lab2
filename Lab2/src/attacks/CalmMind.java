package attacks;

import ru.ifmo.se.pokemon.*;

public final class CalmMind extends StatusMove {

    public CalmMind() {
        super(Type.PSYCHIC, 0, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon self) {
        Effect e = new Effect()
                .stat(Stat.SPECIAL_ATTACK, +1)
                .stat(Stat.SPECIAL_DEFENSE, +1);
    }

    @Override
    protected boolean checkAccuracy(Pokemon v1, Pokemon v2) {
        return true;
    }

    @Override
    protected String describe() {
        return "uses Calm Mind";
    }

}
