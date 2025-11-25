package attacks;

import ru.ifmo.se.pokemon.*;

public final class LeafStorm extends SpecialMove {

    public LeafStorm() {
        super(Type.GRASS, 130, 90);
    }

    @Override
    protected void applySelfEffects(Pokemon self) {
        self.setMod(Stat.SPECIAL_ATTACK, -2);
    }

    @Override
    protected String describe() {
        return "uses Leaf Storm";
    }

}
