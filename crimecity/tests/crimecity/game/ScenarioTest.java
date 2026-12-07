package crimecity.game;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

// Black box tests: complete games, typed commands in and printed text out
class ScenarioTest {

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;

    @AfterEach
    void restoreStreams() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    private String play(String... commands) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream(String.join("\n", commands).getBytes()));
        System.setOut(new PrintStream(output));
        new Game().start();
        return output.toString();
    }

    // Full route: key, attack scroll, guard, health potion, sorcerer
    @Test
    void theGameCanBeWon() {
        String output = play(
                "go street", "go alley", "attack thug", "attack thug", "take warehouse key",
                "go street", "go bar", "take attack scroll", "use attack scroll",
                "go street", "go warehouse",
                "attack guard", "look", "look", "attack guard", "attack guard",
                "take health potion", "use health potion",
                "go tower 1347",
                "attack sorcerer with attack", "attack sorcerer with attack",
                "attack sorcerer with attack", "attack sorcerer with attack");

        assertTrue(output.contains("You rescued your sister before sunrise"), output);
    }

    // The hero can attack again after two commands
    @Test
    void theStunEndsAfterTwoCommands() {
        String output = play(
                "go street", "go alley", "attack thug", "attack thug", "take warehouse key",
                "go street", "go warehouse",
                "attack guard", "attack guard", "look", "quit");

        assertTrue(output.contains("You cannot attack yet"), output);
        assertTrue(output.contains("You are no longer stunned"), output);
    }

    @Test
    void theGameIsLostAtSunrise() {
        // 18 moves of 20 minutes use the whole night
        String[] commands = new String[18];
        for (int i = 0; i < commands.length; i++) {
            commands[i] = i % 2 == 0 ? "go street" : "go home";
        }

        assertTrue(play(commands).contains("The sun is rising"));
    }

    // Defeat when the health reaches 0
    @Test
    void theGameIsLostWithoutHealth() {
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
    void quitEndsTheGame() {
        assertTrue(play("quit").contains("Goodbye"));
    }
}
