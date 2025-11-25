package attacks;

import ru.ifmo.se.pokemon.*;

public final class PlayNice extends StatusMove {

    public PlayNice() {
        super(Type.NORMAL, 0, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon opp) {
        opp.setMod(Stat.ATTACK, -1);
        Effect.confuse(opp);
    }

    @Override
    protected String describe() {
        return "uses Play Nice";
    }

}
