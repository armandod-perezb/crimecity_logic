package crimecity.spell;

import crimecity.characters.GameCharacter;
import crimecity.game.Game;

public class StunSpell extends Spell {

    private static final int MANA_COST = 20;

    public StunSpell() {
        super("Stun", MANA_COST);
    }

    @Override
    public String cast(Game game, GameCharacter target) {
        game.stunHero();
        return "You are stunned! You cannot attack during your next 2 commands.";
    }
}