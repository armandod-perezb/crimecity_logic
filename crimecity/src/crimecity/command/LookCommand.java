package crimecity.command;

import crimecity.characters.GameCharacter;
import crimecity.characters.Hero;
import crimecity.game.Game;
import crimecity.item.Item;
import crimecity.world.Location;

public class LookCommand implements Command{
    @Override
    public String execute(Game game, String[] args){
        Hero hero = game.getHero();
        Location location = hero.getCurrentLocation();

        // with just LOOK: describe the current location
        if(args == null || args.length == 0){
            return location.getFullDescription();
        }

        // with LOOK object: names can have several words (for example: "old key")
        String target = String.join(" ", args);

        // first we look for an item on the floor, then in the backpack
        Item item = location.findItem(target);
        if(item == null){
            item = hero.getBackpack().findItem(target);
        }
        if(item != null){
            return item.getDescription();
        }

        GameCharacter character = location.findCharacter(target);
        if(character != null){
            if(!character.isAlive()){
                return character.getName() + " is lying on the ground, defeated.";
            }
            return character.getName() + " (Health: " + character.getHealth() + ")";
        }

        return "You see no " + target + " here.";
    }

    @Override
    public String getDescription(){
        return "Look around, or examine an item or character";
    }
    @Override
    public int getTime(){
        return 1;
    }
}
