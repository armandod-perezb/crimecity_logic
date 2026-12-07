package crimecity.command;

import crimecity.game.Game;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

// Tests CommandManager with the real commands of the game
public class CommandManagerTest {

    private Game game;
    private CommandManager manager;

    @Before
    public void setUp() {
        game = new Game();
        manager = game.getCommandManager();
    }

    // A registered command is found, whatever the case of its name
    @Test
    public void registerAndHas() {
        CommandManager newManager = new CommandManager();
        newManager.register("quit", new QuitCommand());

        assertTrue(newManager.has("QUIT"));
        assertTrue(newManager.has("Quit"));
        assertFalse(newManager.has("GO"));
    }

    // A removed command is not found anymore
    @Test
    public void unregisterRemovesTheCommand() {
        CommandManager newManager = new CommandManager();
        newManager.register("QUIT", new QuitCommand());

        newManager.unregister("quit");

        assertFalse(newManager.has("QUIT"));
    }

    // The player's input is cleaned before use
    @Test
    public void ignoresCaseAndExtraSpaces() {
        manager.execute("   Go    STREET  ", game);

        assertEquals("street", game.getHero().getCurrentLocation().getName());
    }

    // The command's time is removed from the 360 minutes (GO takes 20)
    @Test
    public void successfulCommandTakesTime() {
        manager.execute("go street", game);

        assertEquals(340, game.getRemainingTime());
    }

    // A mistake does not cost any time
    @Test
    public void failedCommandTakesNoTime() {
        manager.execute("go moon", game);

        assertTrue(game.hasActionFailed());
        assertEquals(360, game.getRemainingTime());
    }

    // Nothing is executed
    @Test
    public void emptyAndUnknownInputTakeNoTime() {
        assertEquals("", manager.execute("   ", game));
        assertTrue(manager.execute("dance", game).startsWith("Unknown command"));
        assertEquals(360, game.getRemainingTime());
    }

    // The message is not 'Unknown command'
    @Test
    public void explainsWhyAttackIsUnavailableWhenStunned() {
        game.stunHero();

        String result = manager.execute("attack Thug", game);

        assertTrue(result.contains("stunned"));
    }
}