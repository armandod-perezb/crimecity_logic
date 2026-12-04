package crimecity.command;

import crimecity.game.Game;
import crimecity.world.World;
import crimecity.world.Location;
import crimecity.world.exit.CodeExit;
import crimecity.world.exit.Exit;
import crimecity.world.exit.LockedExit;
import crimecity.characters.*;

public class GoCommand implements Command{

    @Override
    public String execute(Game game, String[] args) {
        if (args == null || args.length == 0) {
            return "Not location specified";
        }
        Hero hero = game.getHero();

        // First try: all the words are the name of the exit
        String directionName = "";
        for (int i = 0; i < args.length; i++) {
            if (i > 0) {
                directionName = directionName + " ";
            }
            directionName = directionName + args[i];
        }
        String code = null;
        Exit exit = hero.getCurrentLocation().getExit(directionName);

        // Second try: the last word is a code
        if (exit == null && args.length > 1) {
            directionName = "";
            for (int i = 0; i < args.length - 1; i++) {
                if (i > 0) {
                    directionName = directionName + " ";
                }
                directionName = directionName + args[i];
            }
            code = args[args.length - 1];
            exit = hero.getCurrentLocation().getExit(directionName);
        }

        if (exit == null) {
            return "There is no exit called " + directionName + " here.";
        }

        // Each type of exit decides if the hero can go through
        if (!exit.canUse(hero, code)) {
            if (exit instanceof LockedExit) {
                return "It is locked. You need the right key.";
            }
            if (exit instanceof CodeExit) {
                if (code == null) {
                    return "You need to enter a code: GO " + directionName + " <code>";
                } else {
                    return "Wrong code.";
                }
            }
            return "You cannot go that way.";
        }

        // Move the hero and show the new location
        Location target = exit.getTarget();
        hero.setCurrentLocation(target);

        return target.getFullDescription();
    }
}