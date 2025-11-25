package pokemons;

import attacks.NightSlash;
import attacks.CalmMind;
import attacks.ThunderWave;
import attacks.Swagger;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Magearna extends Pokemon {

    public Magearna(String name, int level) {
        super(name, level);

        super.setStats(80, 95, 115, 130, 115, 65);
        super.setType(Type.STEEL, Type.FAIRY);
        this.addMove(new NightSlash());
        this.addMove(new CalmMind());
        this.addMove(new ThunderWave());
        this.addMove(new Swagger());

    }
}
