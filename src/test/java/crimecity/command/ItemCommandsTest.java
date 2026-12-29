package crimecity.command;

import crimecity.characters.Hero;
import crimecity.game.Game;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

// TAKE, USE and DROP
public class ItemCommandsTest {

    private Game game;
    private Hero hero;

    @Before
    public void setUp() {
        game = new Game();
        hero = game.getHero();
    }

    // Executes a command as if the player typed it
    private String run(String input) {
        return game.getCommandManager().execute(input, game);
    }

    // Puts the hero in a place
    private void goTo(String place) {
        hero.setCurrentLocation(game.getWorld().getLocation(place));
    }

    // The item leaves the floor
    @Test
    public void takeMovesTheItemToTheBackpack() {
        run("take detect scroll");

        assertNotNull(hero.getBackpack().findItem("detect scroll"));
        assertNull(hero.getCurrentLocation().findItem("detect scroll"));
    }

    // The thug guards the key
    @Test
    public void cannotTakeAnythingNearALivingEnemy() {
        goTo("alley");

        run("take warehouse key");

        assertTrue(game.hasActionFailed());
        assertTrue(hero.getBackpack().isEmpty());
    }

    // The scroll can be used only once
    @Test
    public void usingAScrollTeachesTheSpellAndConsumesIt() {
        run("take detect scroll");
        run("use detect scroll");

        assertTrue(hero.knowsSpell("detect"));
        assertTrue(hero.getBackpack().isEmpty());
    }

    // Mana is already full, so the potion is not wasted
    @Test
    public void uselessPotionIsKept() {
        goTo("bar");
        run("take mana potion");

        run("use mana potion");

        assertTrue(game.hasActionFailed());
        assertNotNull(hero.getBackpack().findItem("mana potion"));
    }

    // 10 mana left plus 30 from the potion
    @Test
    public void usefulPotionRestoresAndIsConsumed() {
        goTo("bar");
        run("take mana potion");
        hero.useMana(40);

        run("use mana potion");

        assertEquals(40, hero.getMana());
        assertTrue(hero.getBackpack().isEmpty());
    }

    // The item goes to the current location
    @Test
    public void dropPutsTheItemOnTheFloor() {
        run("take detect scroll");
        goTo("street");

        run("drop detect scroll");

        assertNotNull(hero.getCurrentLocation().findItem("detect scroll"));
        assertTrue(hero.getBackpack().isEmpty());
    }

    // No item name, or an item that is not there
    @Test
    public void missingItemsMakeTheCommandFail() {
        String[] inputs = {"take", "take gold", "use", "use gold", "drop", "drop gold"};
        for (String input : inputs) {
            run(input);
            assertTrue(input, game.hasActionFailed());
        }
    }
}