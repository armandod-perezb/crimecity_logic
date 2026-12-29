
package crimecity.command;

import crimecity.game.Game;
import crimecity.characters.Hero;
import crimecity.item.Backpack;
import crimecity.item.Item;
import crimecity.item.Potion;
import crimecity.item.Scroll;
import crimecity.item.Key;

public class UseCommand implements Command {

    // Use an item from the hero's backpack
    @Override
    public String execute(Game game, String[] args) {

        if (args.length == 0) {
            return game.fail("Please specify an item to use.");
        }

        Hero hero = game.getHero();
        Backpack backpack = hero.getBackpack();

        // Find the item in the backpack
        String itemName = String.join(" ", args).trim();
        Item item = backpack.findItem(itemName);

        if (item == null) {
            return game.fail("You don't have that item.");
        }

        // Restore health or mana using a potion
        if (item instanceof Potion) {
            Potion potion = (Potion) item;

            int before = hero.getHealth() + hero.getMana();

            if (potion.getType() == Potion.PotionType.HEALTH) {
                hero.restoreHealth(potion.getRestoreAmount());
            } else {
                hero.restoreMana(potion.getRestoreAmount());
            }

            // Keep the potion if it restored nothing
            if (hero.getHealth() + hero.getMana() == before) {
                return game.fail("You don't need that potion right now.");
            }

            backpack.removeItem(item);
            return "You used " + item.getName() + ".";
        }

        // Learn a spell from a scroll
        if (item instanceof Scroll) {
            Scroll scroll = (Scroll) item;

            if (hero.knowsSpell(scroll.getSpell().getName())) {
                return game.fail("You already know this spell.");
            }

            hero.learnSpell(scroll.getSpell());
            backpack.removeItem(item);

            return "You learned a new spell!";
        }

        // Keys are not used by hand: LockedExit looks for them in the backpack
        if (item instanceof Key) {
            return game.fail("You don't need to use the key. Keep it in your backpack to open its door.");
        }

        return game.fail("You cannot use this item right now.");
    }

    @Override
    public String getDescription() {
        return "Use an item from your backpack: USE <item>";
    }

    @Override
    public int getTime() {
        return 5;
    }
}
