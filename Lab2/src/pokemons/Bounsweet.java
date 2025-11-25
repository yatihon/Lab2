package pokemons;

import attacks.Swagger;
import attacks.SweetScent;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Bounsweet extends Pokemon {
    public Bounsweet(String name, int level) {
        super(name, level);

        super.setStats(42, 30, 38, 30, 38, 32);
        super.setType(Type.GRASS);
        this.addMove(new Swagger());
        this.addMove(new SweetScent());

    }
}
