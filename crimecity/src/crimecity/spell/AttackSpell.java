package crimecity.spell;

import crimecity.characters.GameCharacter;
import crimecity.game.Game;

public class AttackSpell extends Spell {

    private int damage;

    public AttackSpell() {
        super("Attack", 10);
        this.damage = 25;
    }

    @Override
    public String cast(Game game, GameCharacter target) {
        if (target == null) {
            return "There is no one to attack.";
        }
        target.takeDamage(this.damage);
        return "You cast " + getName() + " on " + target.getName()
                + ". It loses " + this.damage + " health points.";
    }
}