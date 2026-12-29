package crimecity.characters;

import crimecity.world.Location;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

// Attacks of the enemies and of the wizard
public class EnemyTest {

    private Location place;
    private Hero hero;

    @Before
    public void setUp() {
        place = new Location("alley");
        hero = new Hero("Agent", place);
    }

    // The hero loses the enemy's damage
    @Test
    public void livingEnemyDealsItsDamage() {
        new Enemy("Thug", 30, 8, place).attack(hero);

        assertEquals(92, hero.getHealth());
    }

    // A defeated enemy cannot attack
    @Test
    public void deadEnemyDealsNoDamage() {
        Enemy thug = new Enemy("Thug", 30, 8, place);
        thug.takeDamage(30);

        thug.attack(hero);

        assertEquals(100, hero.getHealth());
    }

    // An attack must never heal the target
    @Test
    public void negativeDamageBecomesZero() {
        assertEquals(0, new Enemy("Thug", 30, -8, place).getAttackDamage());
    }

    // Without mana the wizard falls back to its normal attack
    @Test
    public void wizardUsesMagicThenNormalAttacks() {
        Wizard wizard = new Wizard("Sorcerer", 90, 8, 10, 20, 10, place);

        wizard.attack(hero);
        assertEquals(80, hero.getHealth());
        assertEquals(0, wizard.getMana());

        wizard.attack(hero);
        assertEquals(72, hero.getHealth());
    }

    // No target: nothing happens and no mana is lost
    @Test
    public void wizardCannotCastOnNoTarget() {
        Wizard wizard = new Wizard("Sorcerer", 90, 8, 10, 20, 10, place);

        assertFalse(wizard.castSpell(null));
        assertEquals(10, wizard.getMana());
    }
}