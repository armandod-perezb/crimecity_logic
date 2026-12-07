package crimecity.characters;

import crimecity.world.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Behaviour shared by every character, tested through an NPC
class GameCharacterTest {

    private Location home;
    private Location street;
    private NPC character;

    @BeforeEach
    void setUp() {
        home = new Location("home");
        street = new Location("street");
        character = new NPC("Bob", "Hello", home);
    }

    // A new character is listed in its location
    @Test
    void registersInItsStartingLocation() {
        assertTrue(home.getCharacters().contains(character));
    }

    // A null starting location is rejected
    @Test
    void cannotStartWithoutLocation() {
        assertThrows(NullPointerException.class, () -> new NPC("Bob", "Hello", null));
    }

    // Too much damage leaves 0 health, and the character is dead
    @Test
    void healthNeverGoesBelowZero() {
        character.takeDamage(500);

        assertEquals(0, character.getHealth());
        assertFalse(character.isAlive());
    }

    // Healing stops at the maximum health
    @Test
    void healthNeverGoesOverMaximum() {
        character.takeDamage(10);
        character.restoreHealth(500);

        assertEquals(100, character.getHealth());
    }

    // The old location loses the character and the new one gets it
    @Test
    void movingUpdatesBothLocations() {
        character.setCurrentLocation(street);

        assertSame(street, character.getCurrentLocation());
        assertFalse(home.getCharacters().contains(character));
        assertTrue(street.getCharacters().contains(character));
    }

    // The character stays where it is
    @Test
    void movingToNullIsIgnored() {
        character.setCurrentLocation(null);

        assertSame(home, character.getCurrentLocation());
    }
}
