package crimecity.command;

import crimecity.game.Game;

public class HelpCommand implements Command{
    @Override 
    public String execute(Game game, String[] args){
        return game.getCommandManager().getCommandNames();
    }

    @Override 
    public String getDescription(){
        return "See all available commands";
    }
    @Override 
    public int getTime(){
        return 0;
    }
}