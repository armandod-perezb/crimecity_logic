package crimecity.command;

import crimecity.game.Game;

public interface Command {

    // Run a command with the game and its arguments
    public String execute(Game game, String[] args);

    // Short description shown by HELP.
    // Each command can override it; by default there is no description.
    public default String getDescription() {
        return "";
    }

    // Time (in minutes) used by this command in the game
    public default int getTime() {
        return 0;
    }
}
