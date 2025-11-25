package pokemons;

import attacks.PlayNice;

public class Steenee extends Bounsweet {

    public Steenee(String name, int level) {
        super(name, level);

        super.setStats(52, 40, 48, 40, 48, 62);
        this.addMove(new PlayNice());

    }
}
