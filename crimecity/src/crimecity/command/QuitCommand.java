package crimecity.command;

import crimecity.game.Game;

public class QuitCommand implements Command {

    @Override
    public String execute(Game game, String[] args) {
        game.quit();
        return "Goodbye! See you soon.";
    }

    @Override
    public String getDescription() {
        return "Quit the game";
    }

}