package crimecity.command;

import crimecity.characters.Hero;
import crimecity.game.Game;
import crimecity.item.Item;

public class DropCommand implements Command {

    // DROP <item>: leave an item from the backpack in the current location
    @Override
    public String execute(Game game, String[] args) {

        if (args.length == 0) {
            return game.fail("Please specify an item to drop: DROP <item>");
        }

        Hero hero = game.getHero();
        String itemName = String.join(" ", args);
        Item item = hero.getBackpack().findItem(itemName);

        if (item == null) {
            return game.fail("You don't have that item.");
        }

        // Move the item from the backpack to the floor
        hero.getBackpack().removeItem(item);
        hero.getCurrentLocation().addItem(item);

        return "You dropped " + item.getName() + ".";
    }

    @Override
    public String getDescription() {
        return "Drop an item from your backpack: DROP <item>";
    }

    @Override
    public int getTime() {
        return 2;
    }
}
