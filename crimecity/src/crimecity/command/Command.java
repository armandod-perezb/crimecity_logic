package crimecity.command;

import crimecity.game.Game;

public abstract class Command {

    // Run a command with the game and its arguments
    public abstract String execute(Game game, String[] args);

    // Short description shown by HELP.
    // Each command can override it; by default there is no description.
    public String getDescription() {
        return "";
    }

    // Time (in minutes) used by this command in the game
    public int getTime() {
        return 0;
    }
}
