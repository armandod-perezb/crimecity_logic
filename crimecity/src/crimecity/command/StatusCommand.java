package crimecity.command;

import crimecity.characters.Hero;
import crimecity.game.Game;
import crimecity.item.Backpack;
import crimecity.item.Item;

import java.util.ArrayList;
import java.util.List;

public class StatusCommand implements Command {

    // STATUS: show the hero's health, mana, remaining time and backpack
    @Override
    public String execute(Game game, String[] args) {
        if(args.length>0){
            return "Invalid Command, just type <STATUS> to see player's status ";
        }

        Hero hero = game.getHero();
        Backpack backpack = hero.getBackpack();

        String text = "Health: " + hero.getHealth() + "\n";
        text = text + "Mana: " + hero.getMana() + "\n";
        text = text + "Time before sunrise: " + game.getRemainingTime() + " minutes\n";
        text = text + "Items in backpack: " + backpack.getItemCount()
                + "/" + backpack.getMaxItems();

        // The names are shown so the player can examine them with LOOK
        if (!backpack.isEmpty()) {
            List<String> itemNames = new ArrayList<>();
            for (Item item : backpack.getItems()) {
                itemNames.add(item.getName());
            }
            text = text + "\nItems: " + String.join(", ", itemNames);
        }

        return text;
    }

    @Override
    public String getDescription() {
        return "Show your health, mana, time and items";
    }
}
