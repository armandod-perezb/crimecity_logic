package crimecity.characters;

import crimecity.spell.AttackSpell;
import crimecity.world.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeroTest {

    private Location home;
    private Hero hero;

    @BeforeEach
    void setUp() {
        home = new Location("home");
        hero = new Hero("Agent", home);
    }

    @Test
    void usesManaOnlyWhenThereIsEnough() {
        assertTrue(hero.useMana(50));
        assertFalse(hero.useMana(1));
        assertEquals(0, hero.getMana());
    }

    @Test
    void refusesNegativeManaUse() {
        assertFalse(hero.useMana(-5));
        assertEquals(50, hero.getMana());
    }

    @Test
    void restoredManaIsCappedAndNegativeAmountIgnored() {
        hero.useMana(10);
        hero.restoreMana(-5);
        assertEquals(40, hero.getMana());

        hero.restoreMana(100);
        assertEquals(50, hero.getMana());
    }

    @Test
    void learnsASpellOnlyOnce() {
        hero.learnSpell(new AttackSpell());
        hero.learnSpell(new AttackSpell());
        hero.learnSpell(null);

        assertEquals(1, hero.getLearnedSpells().size());
        assertTrue(hero.knowsSpell("ATTACK"));
    }

    @Test
    void remembersThePreviousLocation() {
        assertNull(hero.getPreviousLocation());

        hero.setCurrentLocation(new Location("street"));

        assertSame(home, hero.getPreviousLocation());
    }
}
