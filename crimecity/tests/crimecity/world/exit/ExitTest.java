package crimecity.world.exit;

import crimecity.characters.Hero;
import crimecity.item.Key;
import crimecity.world.Location;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

// Conditions to go through each type of exit
public class ExitTest {

    private Location target;
    private Hero hero;

    @Before
    public void setUp() {
        target = new Location("target");
        hero = new Hero("Agent", new Location("start"));
    }

    // An exit to nowhere is rejected
    @Test(expected = IllegalArgumentException.class)
    public void anExitNeedsATarget() {
        new OpenExit(null);
    }

    // No key or code needed
    @Test
    public void openExitCanAlwaysBeUsed() {
        assertTrue(new OpenExit(target).canUse(hero, null));
    }

    // Right code, wrong code and no code
    @Test
    public void codeExitNeedsTheExactCode() {
        CodeExit exit = new CodeExit(target, "1347");

        assertTrue(exit.canUse(hero, "1347"));
        assertFalse(exit.canUse(hero, "0000"));
        assertFalse(exit.canUse(hero, null));
    }

    // No key, wrong key, right key and no hero
    @Test
    public void lockedExitNeedsTheMatchingKey() {
        LockedExit exit = new LockedExit(target, "warehouse");
        assertFalse(exit.canUse(hero, null));

        hero.getBackpack().addItem(new Key("old key", "Wrong door.", 1, "cellar"));
        assertFalse(exit.canUse(hero, null));

        hero.getBackpack().addItem(new Key("warehouse key", "Right door.", 1, "warehouse"));
        assertTrue(exit.canUse(hero, null));
        assertFalse(exit.canUse(null, null));
    }
}