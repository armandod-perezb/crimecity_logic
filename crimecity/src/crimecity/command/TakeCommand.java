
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
        if (args == null || args.length == 0) {
            return "Please specify an item to take.";
        }

        // Check if the game is available
        if (game == null) {
            return "No game is currently running.";
        }

        Hero hero = game.getHero();
        Location location = hero.getCurrentLocation();
        Backpack backpack = hero.getBackpack();

        // Join the words to get the full item name
        String itemName = String.join(" ", args).trim();

        // Find the item in the current location
        Item item = location.findItem(itemName);

        if (item == null) {
            return "There is no item called " + itemName + " here.";
        }

        // Check if the backpack has enough space
        if (!backpack.canAddItem(item)) {
            return "There is not enough space in your backpack.";
        }

        // Add the item to the backpack
        if (!backpack.addItem(item)) {
            return "Could not pick up the item.";
        }

        // Remove the item from the location
        if (!location.removeItem(item)) {
            backpack.removeItem(item);
            return "Could not pick up the item.";
        }

        return "You picked up " + item.getName() + ".";
    }
}
