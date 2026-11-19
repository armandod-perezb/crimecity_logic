package adventure.command;

import adventure.game.Game;

public abstract class Command {

    // Run a command with the game and its arguments
    public abstract String execute(Game game, String[] args);
}
