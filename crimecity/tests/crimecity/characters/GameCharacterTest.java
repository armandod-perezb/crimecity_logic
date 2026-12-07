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

    @Test
    void registersInItsStartingLocation() {
        assertTrue(home.getCharacters().contains(character));
    }

    @Test
    void cannotStartWithoutLocation() {
        assertThrows(NullPointerException.class, () -> new NPC("Bob", "Hello", null));
    }

    @Test
    void healthNeverGoesBelowZero() {
        character.takeDamage(500);

        assertEquals(0, character.getHealth());
        assertFalse(character.isAlive());
    }

    @Test
    void healthNeverGoesOverMaximum() {
        character.takeDamage(10);
        character.restoreHealth(500);

        assertEquals(100, character.getHealth());
    }

    @Test
    void movingUpdatesBothLocations() {
        character.setCurrentLocation(street);

        assertSame(street, character.getCurrentLocation());
        assertFalse(home.getCharacters().contains(character));
        assertTrue(street.getCharacters().contains(character));
    }

    @Test
    void movingToNullIsIgnored() {
        character.setCurrentLocation(null);

        assertSame(home, character.getCurrentLocation());
    }
}
