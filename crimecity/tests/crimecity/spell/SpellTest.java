package crimecity.spell;

import crimecity.characters.Enemy;
import crimecity.game.Game;
import crimecity.world.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpellTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    @Test
    void attackSpellDamagesTheTarget() {
        Enemy enemy = new Enemy("Dummy", 100, 0, new Location("room"));

        new AttackSpell().cast(game, enemy);

        assertEquals(75, enemy.getHealth());
    }

    @Test
    void healingSpellReportsWhatWasReallyRecovered() {
        game.getHero().takeDamage(10);

        String message = new HealingSpell().cast(game, game.getHero());

        assertEquals(100, game.getHero().getHealth());
        assertTrue(message.contains("recovers 10 "));
    }

    @Test
    void spellsHandleAMissingTarget() {
        assertDoesNotThrow(() -> new AttackSpell().cast(game, null));
        assertDoesNotThrow(() -> new HealingSpell().cast(game, null));
    }

    @Test
    void stunSpellStunsTheHero() {
        new StunSpell().cast(game, game.getHero());

        assertTrue(game.isStunned());
        assertFalse(game.getCommandManager().has("ATTACK"));
    }

    @Test
    void detectSpellRevealsHiddenItems() {
        Location warehouse = game.getWorld().getLocation("warehouse");
        game.getHero().setCurrentLocation(warehouse);
        assertNull(warehouse.findItem("secret note"));

        String message = new DetectSpell().cast(game, game.getHero());

        assertNotNull(warehouse.findItem("secret note"));
        assertTrue(message.contains("Guard"));
    }
}
