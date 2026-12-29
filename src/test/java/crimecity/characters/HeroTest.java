package crimecity.characters;

import crimecity.spell.AttackSpell;
import crimecity.world.Location;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

// Mana, spells and movement of the hero
public class HeroTest {

    private Location home;
    private Hero hero;

    @Before
    public void setUp() {
        home = new Location("home");
        hero = new Hero("Agent", home);
    }

    // All the mana can be used, but not more
    @Test
    public void usesManaOnlyWhenThereIsEnough() {
        assertTrue(hero.useMana(50));
        assertFalse(hero.useMana(1));
        assertEquals(0, hero.getMana());
    }

    // A negative cost must not give mana
    @Test
    public void refusesNegativeManaUse() {
        assertFalse(hero.useMana(-5));
        assertEquals(50, hero.getMana());
    }

    // Mana stays between its current value and the maximum
    @Test
    public void restoredManaIsCappedAndNegativeAmountIgnored() {
        hero.useMana(10);
        hero.restoreMana(-5);
        assertEquals(40, hero.getMana());

        hero.restoreMana(100);
        assertEquals(50, hero.getMana());
    }

    // Duplicates and null are ignored
    @Test
    public void learnsASpellOnlyOnce() {
        hero.learnSpell(new AttackSpell());
        hero.learnSpell(new AttackSpell());
        hero.learnSpell(null);

        assertEquals(1, hero.getLearnedSpells().size());
        assertTrue(hero.knowsSpell("ATTACK"));
    }

    // Needed to go back when an enemy blocks the way
    @Test
    public void remembersThePreviousLocation() {
        assertNull(hero.getPreviousLocation());

        hero.setCurrentLocation(new Location("street"));

        assertSame(home, hero.getPreviousLocation());
    }
}
