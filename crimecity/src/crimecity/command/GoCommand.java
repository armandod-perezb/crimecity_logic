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
        if(args == null || args.length == 0){
            return "Not location specified";
        }
        String directionName = args[0].toLowerCase();
        Hero hero = game.getHero();

        // we look for the exit in the current location
        Exit exit = hero.getCurrentLocation().getExit(directionName);
        if(exit == null){
            return "There is no exit called" + directionName + "here.";
        }

        // optional code
        String code=null;
        if(args.length> 1){
            code = args[1];
        }

        //Each type of exit decides if the hero can go through
        if(!exit.canUse(hero, directionName)){
            if(exit instanceof LockedExit){
                return "It is locked. You need the right key.";
            }
            if(exit instanceof CodeExit){
                if(code == null){
                    return "You need to enter a code";
                }else{
                    return "Wrong code";
                }
            }
            return "You cannot go that way";
        }

        //Move the hero and show the new location
        Location target = exit.getTarget();
        hero.setCurrentLocation(target);
        

        return target.getFullDescription();
    }

    @Override 
    public String getDescription()
    {
        return "command to move in the specified direction";
    }

    @Override 
    public int getTime(){
        return 5;
    }
}