package crimecity.command;

import crimecity.game.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Uses stub commands so that CommandManager is tested on its own
class CommandManagerTest {

    private Game game;
    private CommandManager manager;

    @BeforeEach
    void setUp() {
        game = new Game();
        manager = new CommandManager();
    }

    private static Command stub(boolean fails) {
        return new Command() {
            @Override
            public String execute(Game game, String[] args) {
                String result = String.join("|", args);
                return fails ? game.fail(result) : result;
            }

            @Override
            public int getTime() {
                return 7;
            }
        };
    }

    // The player's input is cleaned before use
    @Test
    void ignoresCaseAndExtraSpaces() {
        manager.register("echo", stub(false));

        assertEquals("a|b", manager.execute("  EcHo   a   b ", game));
    }

    // The command's time is removed from the 360 minutes
    @Test
    void successfulCommandTakesTime() {
        manager.register("ECHO", stub(false));

        manager.execute("echo", game);

        assertEquals(353, game.getRemainingTime());
    }

    // A mistake does not cost any time
    @Test
    void failedCommandTakesNoTime() {
        manager.register("ECHO", stub(true));

        manager.execute("echo", game);

        assertEquals(360, game.getRemainingTime());
    }

    // Nothing is executed
    @Test
    void emptyAndUnknownInputTakeNoTime() {
        assertEquals("", manager.execute("   ", game));
        assertTrue(manager.execute("dance", game).startsWith("Unknown command"));
        assertEquals(360, game.getRemainingTime());
    }

    // The message is not 'Unknown command'
    @Test
    void explainsWhyAttackIsUnavailableWhenStunned() {
        game.stunHero();

        String result = game.getCommandManager().execute("attack Thug", game);

        assertTrue(result.contains("stunned"));
    }
}
