package pokemons;

import attacks.StunSpore;
import ru.ifmo.se.pokemon.Type;

public class Masquerain extends Surskit {

    public Masquerain(String name, int level) {
        super(name, level);

        super.setStats(70, 60, 62, 100, 82, 80);
        super.setType(Type.BUG, Type.FLYING);
        this.addMove(new StunSpore());

    }
}