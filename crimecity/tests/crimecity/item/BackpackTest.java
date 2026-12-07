package crimecity.item;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BackpackTest {

    private static Item note(String name, int volume) {
        return new Note(name, "A note.", volume);
    }

    @Test
    void volumeMustBePositive() {
        assertThrows(IllegalArgumentException.class, () -> new Backpack(0));
    }

    @Test
    void holdsAtMostFiveItems() {
        Backpack backpack = new Backpack(15);
        for (int i = 0; i < 5; i++) {
            assertTrue(backpack.addItem(note("note " + i, 1)));
        }

        assertFalse(backpack.addItem(note("one too many", 1)));
        assertEquals(5, backpack.getItemCount());
    }

    @Test
    void acceptsExactlyTheMaximumVolumeButNotMore() {
        Backpack backpack = new Backpack(3);

        assertTrue(backpack.addItem(note("big", 3)));
        assertFalse(backpack.addItem(note("small", 1)));
        assertEquals(3, backpack.getUsedVolume());
    }

    @Test
    void refusesNullAndOtherBackpacks() {
        Backpack backpack = new Backpack(15);

        assertFalse(backpack.addItem(null));
        assertFalse(backpack.addItem(new Backpack(5)));
        assertTrue(backpack.isEmpty());
    }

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
