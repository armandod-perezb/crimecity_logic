package crimecity.spell;

import crimecity.characters.Enemy;
import crimecity.game.Game;
import crimecity.world.Location;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

// Effect of each spell
public class SpellTest {

    private Game game;

    @Before
    public void setUp() {
        game = new Game();
    }

    // The Attack spell removes 25 health points
    @Test
    public void attackSpellDamagesTheTarget() {
        Enemy enemy = new Enemy("Dummy", 100, 0, new Location("room"));

        new AttackSpell().cast(game, enemy);

        assertEquals(75, enemy.getHealth());
    }

    // Only 10 points are missing, so the message says 10
    @Test
    public void healingSpellReportsWhatWasReallyRecovered() {
        game.getHero().takeDamage(10);

        String message = new HealingSpell().cast(game, game.getHero());

        assertEquals(100, game.getHero().getHealth());
        assertTrue(message.contains("recovers 10 "));
    }

    // A null target must not crash the game
    // (if one of these lines throws an exception, the test fails)
    @Test
    public void spellsHandleAMissingTarget() {
        new AttackSpell().cast(game, null);
        new HealingSpell().cast(game, null);
    }

    // ATTACK is removed while the hero is stunned
    @Test
    public void stunSpellStunsTheHero() {
        new StunSpell().cast(game, game.getHero());

        assertTrue(game.isStunned());
        assertFalse(game.getCommandManager().has("ATTACK"));
    }

    // The note appears and the guard is sensed
    @Test
    public void detectSpellRevealsHiddenItems() {
        Location warehouse = game.getWorld().getLocation("warehouse");
        game.getHero().setCurrentLocation(warehouse);
        assertNull(warehouse.findItem("secret note"));

        String message = new DetectSpell().cast(game, game.getHero());

        assertNotNull(warehouse.findItem("secret note"));
        assertTrue(message.contains("Guard"));
    }
}