package crimecity.game;

import org.junit.Test;

import static org.junit.Assert.*;

// Black box tests: complete games, typed commands in and returned text out
public class ScenarioTest {

    // Plays the given commands and returns all the text the game answered
    private String play(Game game, String... commands) {
        StringBuilder output = new StringBuilder();
        for (String command : commands) {
            output.append(game.processTurn(command)).append("\n");
        }
        return output.toString();
    }

    private String play(String... commands) {
        return play(new Game(), commands);
    }

    // Full route: key, attack scroll, guard, health potion, sorcerer
    @Test
    public void theGameCanBeWon() {
        String output = play(
                "go street", "go alley", "attack thug", "attack thug", "take warehouse key",
                "go street", "go bar", "take attack scroll", "use attack scroll",
                "go street", "go warehouse",
                "attack guard", "look", "look", "attack guard", "attack guard",
                "take health potion", "use health potion",
                "go tower 1347",
                "attack sorcerer with attack", "attack sorcerer with attack",
                "attack sorcerer with attack", "attack sorcerer with attack");

        assertTrue(output, output.contains("You rescued your sister before sunrise"));
    }

    // The hero can attack again after two commands
    @Test
    public void theStunEndsAfterTwoCommands() {
        String output = play(
                "go street", "go alley", "attack thug", "attack thug", "take warehouse key",
                "go street", "go warehouse",
                "attack guard", "attack guard", "look", "quit");

        assertTrue(output, output.contains("You cannot attack yet"));
        assertTrue(output, output.contains("You are no longer stunned"));
    }

    @Test
    public void theGameIsLostAtSunrise() {
        // 18 moves of 20 minutes use the whole night
        String[] commands = new String[18];
        for (int i = 0; i < commands.length; i++) {
            if (i % 2 == 0) {
                commands[i] = "go street";
            } else {
                commands[i] = "go home";
            }
        }

        String output = play(commands);

        assertTrue(output, output.contains("The sun is rising"));
    }

    // Defeat when the health reaches 0
    @Test
    public void theGameIsLostWithoutHealth() {
        Game game = new Game();
        // The hero is already badly hurt before the fight
        game.getHero().takeDamage(95);

        String output = play(game, "go street", "go alley", "attack thug");

        assertTrue(output, output.contains("You have no health left"));
    }

    // QUIT says goodbye and ends the game
    @Test
    public void quitEndsTheGame() {
        Game game = new Game();

        String output = play(game, "quit");

        assertTrue(output, output.contains("Goodbye"));
        assertEquals("Game is already over", game.processTurn("look"));
    }
}
