package crimecity.world.exit;

import crimecity.characters.Hero;
import crimecity.item.Key;
import crimecity.world.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExitTest {

    private Location target;
    private Hero hero;

    @BeforeEach
    void setUp() {
        target = new Location("target");
        hero = new Hero("Agent", new Location("start"));
    }

    @Test
    void anExitNeedsATarget() {
        assertThrows(IllegalArgumentException.class, () -> new OpenExit(null));
    }

    @Test
    void openExitCanAlwaysBeUsed() {
        assertTrue(new OpenExit(target).canUse(hero, null));
    }

    @Test
    void codeExitNeedsTheExactCode() {
        CodeExit exit = new CodeExit(target, "1347");

        assertTrue(exit.canUse(hero, "1347"));
        assertFalse(exit.canUse(hero, "0000"));
        assertFalse(exit.canUse(hero, null));
    }

    @Test
    void lockedExitNeedsTheMatchingKey() {
        LockedExit exit = new LockedExit(target, "warehouse");
        assertFalse(exit.canUse(hero, null));

        hero.getBackpack().addItem(new Key("old key", "Wrong door.", 1, "cellar"));
        assertFalse(exit.canUse(hero, null));

        hero.getBackpack().addItem(new Key("warehouse key", "Right door.", 1, "warehouse"));
        assertTrue(exit.canUse(hero, null));
        assertFalse(exit.canUse(null, null));
    }
}
