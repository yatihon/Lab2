package pokemons;

import attacks.Scald;
import attacks.Rest;
import attacks.IceBeam;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Surskit extends Pokemon {

    public Surskit(String name, int level) {
        super(name, level);

        super.setStats(40, 30, 32, 50, 52, 65);
        super.setType(Type.BUG, Type.WATER);
        this.addMove(new Scald());
        this.addMove(new Rest());
        this.addMove(new IceBeam());

    }
}
