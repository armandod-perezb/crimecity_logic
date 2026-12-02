package crimecity.spell;

import crimecity.characters.GameCharacter;
import crimecity.game.Game;

public abstract class Spell {

    private final String name;
    private final int manaCost;

    public Spell(String name, int manaCost) {
        this.name = name;
        this.manaCost = manaCost;
    }

    public String getName() {
        return this.name;
    }

    public int getManaCost() {
        return this.manaCost;
    }

    // The effect of the spell: each spell does it in its own way
    public abstract String cast(Game game, GameCharacter target);
}