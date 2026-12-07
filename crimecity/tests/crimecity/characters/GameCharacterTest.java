package crimecity.characters;

import crimecity.world.Location;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

// Behaviour shared by every character, tested through an NPC
public class GameCharacterTest {

    private Location home;
    private Location street;
    private NPC character;

    @Before
    public void setUp() {
        home = new Location("home");
        street = new Location("street");
        character = new NPC("Bob", "Hello", home);
    }

    // A new character is listed in its location
    @Test
    public void registersInItsStartingLocation() {
        assertTrue(home.getCharacters().contains(character));
    }

    // A null starting location is rejected
    @Test(expected = NullPointerException.class)
    public void cannotStartWithoutLocation() {
        new NPC("Bob", "Hello", null);
    }

    // Too much damage leaves 0 health, and the character is dead
    @Test
    public void healthNeverGoesBelowZero() {
        character.takeDamage(500);

        assertEquals(0, character.getHealth());
        assertFalse(character.isAlive());
    }

    // Healing stops at the maximum health
    @Test
    public void healthNeverGoesOverMaximum() {
        character.takeDamage(10);
        character.restoreHealth(500);

        assertEquals(100, character.getHealth());
    }

    // The old location loses the character and the new one gets it
    @Test
    public void movingUpdatesBothLocations() {
        character.setCurrentLocation(street);

        assertSame(street, character.getCurrentLocation());
        assertFalse(home.getCharacters().contains(character));
        assertTrue(street.getCharacters().contains(character));
    }

    // The character stays where it is
    @Test
    public void movingToNullIsIgnored() {
        character.setCurrentLocation(null);

        assertSame(home, character.getCurrentLocation());
    }
}