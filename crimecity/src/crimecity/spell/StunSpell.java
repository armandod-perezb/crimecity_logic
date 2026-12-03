package crimecity.spell;

import crimecity.command.CommandManager;
import crimecity.characters.GameCharacter;
import crimecity.game.Game;

public class StunSpell extends Spell {

    private static final int MANA_COST = 20;

    public StunSpell() {
        super("Stun", MANA_COST);
    }

    @Override
    public String cast(Game game, GameCharacter target) {
        CommandManager manager = game.getCommandManager();
        manager.unregister("ATTACK");
        return "You are stunned! You can no longer attack.";
    }
}