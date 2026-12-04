package crimecity.command;

import crimecity.characters.Hero;
import crimecity.game.Game;
import crimecity.spell.AttackSpell;
import crimecity.spell.Spell;
import crimecity.spell.StunSpell;

public class CastCommand implements Command {

    // CAST <spell>: use a learned spell on yourself, without attacking
    @Override
    public String execute(Game game, String[] args) {

        if (args.length == 0) {
            return game.fail("Please specify a spell: CAST <spell>");
        }

        Hero hero = game.getHero();
        String spellName = String.join(" ", args);
        Spell spell = hero.findSpell(spellName);

        if (spell == null) {
            return game.fail("You don't know the spell " + spellName + ".");
        }
        if (spell instanceof AttackSpell) {
            return game.fail("Use it in a fight: ATTACK <enemy> WITH " + spell.getName());
        }
        if (spell instanceof StunSpell) {
            return game.fail("Only your enemies can use " + spell.getName() + ".");
        }
        if (!hero.useMana(spell.getManaCost())) {
            return game.fail("You don't have enough mana.");
        }

        return spell.cast(game, hero);
    }

    @Override
    public String getDescription() {
        return "Use a spell on yourself: CAST <spell>";
    }

    @Override
    public int getTime() {
        return 10;
    }
}
