package crimecity.command;

import crimecity.game.Game;
import crimecity.characters.*;

public class GoCommand implements Command{
    @Override
    public String execute(Game game, String[] args) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override 
    public String getDescription()
    {
        return "command to move in the specified direction";
    }
}