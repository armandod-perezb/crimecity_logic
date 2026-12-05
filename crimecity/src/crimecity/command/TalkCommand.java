package crimecity.command;

import crimecity.characters.GameCharacter;
import crimecity.characters.Hero;
import crimecity.game.Game;
import crimecity.world.Location;

public class TalkCommand implements Command {

    // Talk to a character in the current location
    @Override
    public String execute(Game game, String[] args) {
        if (args.length == 0) {
            return game.fail("Who do you want to talk to?");
        }

        // Put the words back together to get the full name
        String s = "";
        for (int i = 0; i < args.length; i++) {
            if (i > 0) {
                s = s + " ";
            }
            s = s + args[i];
        }

        Hero hero = game.getHero();
        Location place = hero.getCurrentLocation();
        GameCharacter character = place.findCharacter(s);

        if (character == null || character == hero) {
            return game.fail("There is no one called " + s + " here.");
        }
        if (!character.isAlive()) {
            return game.fail(character.getName() + " cannot talk anymore.");
        }
        return character.getName() + ": " + character.interact();
    }

    @Override
    public String getDescription() {
        return "Talk to a character: TALK <name>";
    }

    @Override
    public int getTime() {
        return 5;
    }
}
