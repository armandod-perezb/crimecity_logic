package crimecity.spell;

import crimecity.characters.GameCharacter;
import crimecity.game.Game;

public class HealingSpell extends Spell {

    private int amount;

    public HealingSpell() {
        super("Healing", 15);
        this.amount = 30;
    }

    @Override
    public String cast(Game game, GameCharacter target) {
        if (target == null) {
            return "There is no one to heal.";
        }
        target.heal(this.amount);
        return "You cast " + getName() + ". " + target.getName()
                + " recovers " + this.amount + " health points.";
    }
}