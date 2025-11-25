package attacks;

import ru.ifmo.se.pokemon.*;

public final class Rest extends StatusMove {

    public Rest() {
        super(Type.PSYCHIC, 0, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon self) {
        int recovery = (int)(self.getStat(Stat.HP) - self.getHP());
        self.setMod(Stat.HP, recovery);

        Effect sleep = new Effect().condition(Status.SLEEP).turns(2);
        self.addEffect(sleep);
    }

    @Override
    protected String describe() {
        return "uses Rest";
    }

}
