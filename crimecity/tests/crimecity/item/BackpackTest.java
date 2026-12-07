package crimecity.item;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Limits of the backpack: number of items and volume
class BackpackTest {

    private static Item note(String name, int volume) {
        return new Note(name, "A note.", volume);
    }

    // A backpack without space cannot be created
    @Test
    void volumeMustBePositive() {
        assertThrows(IllegalArgumentException.class, () -> new Backpack(0));
    }

    // The sixth item is refused
    @Test
    void holdsAtMostFiveItems() {
        Backpack backpack = new Backpack(15);
        for (int i = 0; i < 5; i++) {
            assertTrue(backpack.addItem(note("note " + i, 1)));
        }

        assertFalse(backpack.addItem(note("one too many", 1)));
        assertEquals(5, backpack.getItemCount());
    }

    // Boundary case of the volume
    @Test
    void acceptsExactlyTheMaximumVolumeButNotMore() {
        Backpack backpack = new Backpack(3);

        assertTrue(backpack.addItem(note("big", 3)));
        assertFalse(backpack.addItem(note("small", 1)));
        assertEquals(3, backpack.getUsedVolume());
    }

    // Invalid items are not stored
    @Test
    void refusesNullAndOtherBackpacks() {
        Backpack backpack = new Backpack(15);

        assertFalse(backpack.addItem(null));
        assertFalse(backpack.addItem(new Backpack(5)));
        assertTrue(backpack.isEmpty());
    }

    // Search by name, with unknown and null names
    @Test
    void findsAnItemIgnoringCase() {
        Backpack backpack = new Backpack(15);
        Item item = note("Secret Note", 1);
        backpack.addItem(item);

        assertSame(item, backpack.findItem("secret note"));
        assertNull(backpack.findItem("key"));
        assertNull(backpack.findItem(null));
    }
}
