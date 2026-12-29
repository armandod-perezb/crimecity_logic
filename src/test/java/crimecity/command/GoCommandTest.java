package crimecity.command;

import crimecity.game.Game;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

// GO: moving between locations
public class GoCommandTest {

    private Game game;

    @Before
    public void setUp() {
        game = new Game();
    }

    // Executes a command as if the player typed it
    private String run(String input) {
        return game.getCommandManager().execute(input, game);
    }

    // Name of the place where the hero is
    private String place() {
        return game.getHero().getCurrentLocation().getName();
    }

    // The direction ignores case and the move takes 20 minutes
    @Test
    public void movesThroughAnOpenExit() {
        run("go STREET");

        assertEquals("street", place());
        assertEquals(340, game.getRemainingTime());
    }

    // The hero does not move and no time passes
    @Test
    public void refusesMissingOrUnknownDirection() {
        run("go");
        run("go moon");

        assertEquals("home", place());
        assertEquals(360, game.getRemainingTime());
    }

    // The hero stays in the street
    @Test
    public void warehouseIsLockedWithoutTheKey() {
        run("go street");

        assertTrue(run("go warehouse").contains("locked"));
        assertEquals("street", place());
    }

    // No code, wrong code, then the right one
    @Test
    public void towerNeedsTheRightCode() {
        game.getHero().setCurrentLocation(game.getWorld().getLocation("warehouse"));
        // The guard only lets the hero go back, so it is defeated first
        game.getHero().getCurrentLocation().findCharacter("Guard").takeDamage(45);

        assertTrue(run("go tower").contains("enter a code"));
        assertEquals("Wrong code", run("go tower 0000"));
        run("go tower 1347");

        assertEquals("tower", place());
    }

    // The tower is blocked, the street is not
    @Test
    public void livingEnemyOnlyLetsTheHeroGoBack() {
        game.getHero().setCurrentLocation(game.getWorld().getLocation("street"));
        game.getHero().setCurrentLocation(game.getWorld().getLocation("warehouse"));

        run("go tower 1347");
        assertEquals("warehouse", place());

        run("go street");
        assertEquals("street", place());
    }
}