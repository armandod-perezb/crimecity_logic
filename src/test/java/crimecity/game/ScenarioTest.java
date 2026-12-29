package crimecity.game;

import org.junit.After;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

// Black box tests: complete games, typed commands in and printed text out
public class ScenarioTest {

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;

    // Gives back the real keyboard and screen after each test
    @After
    public void restoreStreams() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    // Plays a game with the given commands and returns everything the game printed
    private String play(String... commands) {
        String s = "";
        for (String command : commands) {
            s = s + command + "\n";
        }

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream(s.getBytes()));
        System.setOut(new PrintStream(output));
        new Game().start();
        return output.toString();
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

        assertTrue(play(commands).contains("The sun is rising"));
    }

    // Defeat when the health reaches 0
    @Test
    public void theGameIsLostWithoutHealth() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream("go street\ngo alley\nattack thug".getBytes()));
        System.setOut(new PrintStream(output));
        Game game = new Game();
        // The hero is already badly hurt before the fight
        game.getHero().takeDamage(95);
        game.start();

        assertTrue(output.toString().contains("You have no health left"));
    }

    // QUIT says goodbye and stops the loop
    @Test
    public void quitEndsTheGame() {
        assertTrue(play("quit").contains("Goodbye"));
    }
}