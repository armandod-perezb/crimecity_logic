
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

        if (game == null || game.getHero() == null) {
            return "No hero is available.";
        }

        if (args == null || args.length == 0) {
            return "Please specify an item to use.";
        }

        Hero hero = game.getHero();
        Backpack backpack = hero.getBackpack();

        // Find the item in the backpack
        String itemName = String.join(" ", args).trim();
        Item item = backpack.findItem(itemName);

        if (item == null) {
            return "You don't have that item.";
        }

        // Restore health or mana using a potion
        if (item instanceof Potion) {
            Potion potion = (Potion) item;

            if (potion.getType() == Potion.PotionType.HEALTH) {
                hero.restoreHealth(potion.getRestoreAmount());
            } else {
                hero.restoreMana(potion.getRestoreAmount());
            }

            backpack.removeItem(item);
            return "You used " + item.getName() + ".";
        }

        // Learn a spell from a scroll
        if (item instanceof Scroll) {
            Scroll scroll = (Scroll) item;

            if (hero.getLearnedSpells().contains(scroll.getSpell())) {
                return "You already know this spell.";
            }

            hero.learnSpell(scroll.getSpell());
            backpack.removeItem(item);

            return "You learned a new spell!";
        }

       // Keys are used to unlock doors
        if (item instanceof Key) {

        // TODO: Add the method in LockedExit to check the key
        // and unlock the door. This part will be done by
        // the teammate working on the world/exit package.

        return "Specify which door you want to unlock.";
}

        return "You cannot use this item right now.";
    }
}
