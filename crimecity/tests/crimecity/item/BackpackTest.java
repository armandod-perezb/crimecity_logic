package crimecity.item;

import org.junit.Test;

import static org.junit.Assert.*;

// Limits of the backpack: number of items and volume
public class BackpackTest {

    // Creates a simple item to put in the backpack
    private static Item note(String name, int volume) {
        return new Note(name, "A note.", volume);
    }

    // A backpack without space cannot be created
    @Test(expected = IllegalArgumentException.class)
    public void volumeMustBePositive() {
        new Backpack(0);
    }

    // The sixth item is refused
    @Test
    public void holdsAtMostFiveItems() {
        Backpack backpack = new Backpack(15);
        for (int i = 0; i < 5; i++) {
            assertTrue(backpack.addItem(note("note " + i, 1)));
        }

        assertFalse(backpack.addItem(note("one too many", 1)));
        assertEquals(5, backpack.getItemCount());
    }

    // Boundary case of the volume
    @Test
    public void acceptsExactlyTheMaximumVolumeButNotMore() {
        Backpack backpack = new Backpack(3);

        assertTrue(backpack.addItem(note("big", 3)));
        assertFalse(backpack.addItem(note("small", 1)));
        assertEquals(3, backpack.getUsedVolume());
    }

    // Invalid items are not stored
    @Test
    public void refusesNullAndOtherBackpacks() {
        Backpack backpack = new Backpack(15);

        assertFalse(backpack.addItem(null));
        assertFalse(backpack.addItem(new Backpack(5)));
        assertTrue(backpack.isEmpty());
    }

    // Search by name, with unknown and null names
    @Test
    public void findsAnItemIgnoringCase() {
        Backpack backpack = new Backpack(15);
        Item item = note("Secret Note", 1);
        backpack.addItem(item);

        assertSame(item, backpack.findItem("secret note"));
        assertNull(backpack.findItem("key"));
        assertNull(backpack.findItem(null));
    }
}