package crimecity.spell;

import crimecity.characters.GameCharacter;
import crimecity.game.Game;

public class AttackSpell extends Spell {

    private static final int MANA_COST = 10;
    private static final int DAMAGE = 25;

    public AttackSpell() {
        super("Attack", MANA_COST);
    }

    @Override
    public String cast(Game game, GameCharacter target) {
        if (target == null) {
            return "There is no one to attack.";
        }
        target.takeDamage(DAMAGE);
        return "You cast " + getName() + " on " + target.getName()
                + ". It loses " + DAMAGE + " health points.";
    }
}