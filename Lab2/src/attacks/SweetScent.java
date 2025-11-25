package attacks;

import ru.ifmo.se.pokemon.*;

public final class SweetScent extends StatusMove {

    public SweetScent() {
        super(Type.NORMAL, 0, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon opp) {
        opp.setMod(Stat.EVASION, -1);
    }

    @Override
    protected String describe() {
        return "uses Sweet Scent";
    }

}
