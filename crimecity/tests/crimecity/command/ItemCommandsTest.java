package crimecity.command;

import crimecity.characters.Hero;
import crimecity.game.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// TAKE, USE and DROP
class ItemCommandsTest {

    private Game game;
    private Hero hero;

    @BeforeEach
    void setUp() {
        game = new Game();
        hero = game.getHero();
    }

    private String run(String input) {
        return game.getCommandManager().execute(input, game);
    }

    private void goTo(String place) {
        hero.setCurrentLocation(game.getWorld().getLocation(place));
    }

    // The item leaves the floor
    @Test
    void takeMovesTheItemToTheBackpack() {
        run("take detect scroll");

        assertNotNull(hero.getBackpack().findItem("detect scroll"));
        assertNull(hero.getCurrentLocation().findItem("detect scroll"));
    }

    // The thug guards the key
    @Test
    void cannotTakeAnythingNearALivingEnemy() {
        goTo("alley");

        run("take warehouse key");

        assertTrue(game.hasActionFailed());
        assertTrue(hero.getBackpack().isEmpty());
    }

    // The scroll can be used only once
    @Test
    void usingAScrollTeachesTheSpellAndConsumesIt() {
        run("take detect scroll");
        run("use detect scroll");

        assertTrue(hero.knowsSpell("detect"));
        assertTrue(hero.getBackpack().isEmpty());
    }

    // Mana is already full, so the potion is not wasted
    @Test
    void uselessPotionIsKept() {
        goTo("bar");
        run("take mana potion");

        run("use mana potion");

        assertTrue(game.hasActionFailed());
        assertNotNull(hero.getBackpack().findItem("mana potion"));
    }

    // 10 mana left plus 30 from the potion
    @Test
    void usefulPotionRestoresAndIsConsumed() {
        goTo("bar");
        run("take mana potion");
        hero.useMana(40);

        run("use mana potion");

        assertEquals(40, hero.getMana());
        assertTrue(hero.getBackpack().isEmpty());
    }

    // The item goes to the current location
    @Test
    void dropPutsTheItemOnTheFloor() {
        run("take detect scroll");
        goTo("street");

        run("drop detect scroll");

        assertNotNull(hero.getCurrentLocation().findItem("detect scroll"));
        assertTrue(hero.getBackpack().isEmpty());
    }

    // No item name, or an item that is not there
    @Test
    void missingItemsMakeTheCommandFail() {
        for (String input : new String[] {"take", "take gold", "use", "use gold", "drop", "drop gold"}) {
            run(input);
            assertTrue(game.hasActionFailed(), input);
        }
    }
}
