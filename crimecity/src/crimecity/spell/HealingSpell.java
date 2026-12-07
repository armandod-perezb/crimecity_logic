package crimecity.spell;

import crimecity.characters.GameCharacter;
import crimecity.game.Game;

public class HealingSpell extends Spell {

    private static final int MANA_COST = 15;
    private static final int HEAL_AMOUNT = 30;

    public HealingSpell() {
        super("Healing", MANA_COST);
    }

    @Override
    public String cast(Game game, GameCharacter target) {
        if (target == null) {
            return "There is no one to heal.";
        }
        int before = target.getHealth();
        target.restoreHealth(HEAL_AMOUNT);
        // Health cannot go over the maximum, so we count what was really recovered
        int recovered = target.getHealth() - before;
        return "You cast " + getName() + ". " + target.getName()
                + " recovers " + recovered + " health points.";
    }
}