
package crimecity.command;

import crimecity.game.Game;
import crimecity.characters.Hero;
import crimecity.item.Backpack;
import crimecity.item.Item;
import crimecity.world.Location;

public class TakeCommand implements Command {

    // Pick up an item from the current location
    @Override
    public String execute(Game game, String[] args) {

        // Check if an item name was provided
        if (args.length == 0) {
            return game.fail("Please specify an item to take.");
        }

        Hero hero = game.getHero();
        Location location = hero.getCurrentLocation();
        Backpack backpack = hero.getBackpack();

        // Enemies guard the items of their location
        if (location.hasLivingEnemy()) {
            return game.fail("An enemy stops you from taking anything.");
        }

        // Join the words to get the full item name
        String itemName = String.join(" ", args).trim();

        // Find the item in the current location
        Item item = location.findItem(itemName);

        if (item == null) {
            return game.fail("There is no item called " + itemName + " here.");
        }

        // addItem returns false if there is not enough space
        if (!backpack.addItem(item)) {
            return game.fail("There is not enough space in your backpack.");
        }

        // Remove the item from the location
        location.removeItem(item);

        return "You picked up " + item.getName() + ".";
    }

    @Override
    public String getDescription() {
        return "Pick up an item: TAKE <item>";
    }

    @Override
    public int getTime() {
        return 2;
    }
}
