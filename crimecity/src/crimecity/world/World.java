package crimecity.world;

import crimecity.characters.Enemy;
import crimecity.characters.Hero;
import crimecity.characters.NPC;
import crimecity.characters.Wizard;
import crimecity.item.Key;
import crimecity.item.Note;
import crimecity.item.Potion;
import crimecity.item.Scroll;
import crimecity.spell.AttackSpell;
import crimecity.spell.DetectSpell;
import crimecity.spell.HealingSpell;
import crimecity.spell.StunSpell;
import crimecity.world.exit.CodeExit;
import crimecity.world.exit.LockedExit;
import crimecity.world.exit.OpenExit;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class World {

    private final Map<String, Location> locations;

    // Location where the hero starts the game
    private Location start;

    // Characters needed to know if the game is won
    private Wizard sorcerer;
    private NPC sister;

    public World() {
        locations = new HashMap<>();
        createMap();
    }

    // Creates the locations, then their exits, items and characters
    private void createMap() {
        Location home = new Location("home",
                "Your apartment. The phone has just rung: your sister has been kidnapped.");
        Location street = new Location("street",
                "A dark street. A metal door leads to an old warehouse.");
        Location bar = new Location("bar",
                "An empty bar. Someone scratched on the counter: 'tower code 1347'.");
        Location alley = new Location("alley",
                "A narrow alley that smells of trouble.");
        Location warehouse = new Location("warehouse",
                "A dusty warehouse. A door with a keypad leads to the tower.");
        Location tower = new Location("tower",
                "The top of the tower. The sorcerer is waiting for you.");

        addLocation(home);
        addLocation(street);
        addLocation(bar);
        addLocation(alley);
        addLocation(warehouse);
        addLocation(tower);
        this.start = home;

        // Exits
        home.addExit("street", new OpenExit(street));
        street.addExit("home", new OpenExit(home));
        street.addExit("bar", new OpenExit(bar));
        street.addExit("alley", new OpenExit(alley));
        street.addExit("warehouse", new LockedExit(warehouse, "warehouse"));
        bar.addExit("street", new OpenExit(street));
        alley.addExit("street", new OpenExit(street));
        warehouse.addExit("street", new OpenExit(street));
        warehouse.addExit("tower", new CodeExit(tower, "1347"));
        tower.addExit("warehouse", new OpenExit(warehouse));

        // Items
        home.addItem(new Scroll("detect scroll", "A scroll that teaches the Detect spell.",
                1, new DetectSpell()));
        bar.addItem(new Scroll("attack scroll", "A scroll that teaches the Attack spell.",
                1, new AttackSpell()));
        bar.addItem(new Potion("mana potion", "Restores 30 mana points.",
                2, Potion.PotionType.MANA, 30));
        alley.addItem(new Key("warehouse key", "A rusty key with the word WAREHOUSE.",
                1, "warehouse"));
        warehouse.addItem(new Potion("health potion", "Restores 40 health points.",
                2, Potion.PotionType.HEALTH, 40));
        warehouse.addItem(new Scroll("healing scroll", "A scroll that teaches the Healing spell.",
                1, new HealingSpell()));

        // Hidden items (only the Detect spell reveals them)
        warehouse.addHiddenItem(new Note("secret note",
                "Your sister's handwriting: 'The sorcerer runs out of mana after three spells.'", 1));

        // Characters (they add themselves to their location)
        new Enemy("Thug", 30, 8, alley);

        Enemy guard = new Enemy("Guard", 45, 10, warehouse);
        guard.setSpell(new StunSpell());

        this.sorcerer = new Wizard("Sorcerer", 90, 8, 30, 20, 10, tower);
        this.sister = new NPC("Sister", "You came for me!", tower);
    }

    // The sister is rescued when the sorcerer is defeated and the hero is with her
    public boolean isSisterRescued(Hero hero) {
        return !sorcerer.isAlive()
                && hero.getCurrentLocation() == sister.getCurrentLocation();
    }

    public void addLocation(Location loc) {
        locations.put(loc.getName(), loc);
    }

    // get location by name
    public Location getLocation(String name) {
        return locations.get(name);
    }

    //location.values() returns a Location Collection
    //we return an collection view that is unmodifiable
    //we can only read its elements, if new elements are added in the original structure we can see them too
    public Collection<Location> getLocations() {
        return Collections.unmodifiableCollection(locations.values());
    }

    // Get the location where the hero starts
    public Location getStart() {
        return this.start;
    }
}
