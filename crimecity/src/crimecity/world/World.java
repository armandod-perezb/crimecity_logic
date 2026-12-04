package crimecity.world;

import crimecity.characters.Enemy;
import crimecity.characters.NPC;
import crimecity.characters.Wizard;
import crimecity.item.Key;
import crimecity.item.Potion;
import crimecity.item.Scroll;
import crimecity.spell.HealingSpell;
import crimecity.spell.StunSpell;
import crimecity.world.exit.CodeExit;
import crimecity.world.exit.LockedExit;
import crimecity.world.exit.OpenExit;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class World {

    // Guard
    private static final int GUARD_HEALTH = 50;
    private static final int GUARD_DAMAGE = 10;

    // Trafficker (final boss)
    private static final int TRAFFICKER_HEALTH = 120;
    private static final int TRAFFICKER_DAMAGE = 15;
    private static final int TRAFFICKER_MANA = 60;
    private static final int TRAFFICKER_MAGIC_DAMAGE = 25;
    private static final int TRAFFICKER_SPELL_COST = 20;

    // Potions
    private static final int HEALTH_POTION_AMOUNT = 30;
    private static final int MANA_POTION_AMOUNT = 20;

    private final Map<String, Location> locations;

    // Location where the hero starts the game
    private Location start;

    // Secret code of the warehouse door (random for each game)
    private String warehouseCode;

    // The final boss: the trafficker (a sorcerer)
    private Wizard trafficker;

    public World() {
        locations = new HashMap<>();

        // Locations
        Location home = new Location("home",
                "Your apartment. The phone has just rung: your sister has been kidnapped.");

        Location avenue = new Location("avenue",
                "A wide avenue. The streetlights are on and a few people are still out. "
                + "At the end, you can see the police station.");
        Location barStreet = new Location("bar street",
                "A noisy street. Music and laughter come out of the bar.");
        Location alley = new Location("alley",
                "A dark and empty alley. Nobody comes here at night. "
                + "It leads to the old warehouse.");

        Location policeStation = new Location("police station",
                "The police station. A few colleagues are still working.");
        Location bar = new Location("bar",
                "A smoky bar. People here know everything that happens in the neighborhood.");
        Location warehouse = new Location("warehouse",
                "The trafficker's warehouse. Boxes everywhere, and stairs going up to the roof.");
        Location rooftop = new Location("rooftop",
                "The rooftop of the warehouse. A trapdoor leads down into the darkness.");
        Location basement = new Location("basement",
                "A cold basement. You hear someone crying in the dark.");

        addLocation(home);
        addLocation(avenue);
        addLocation(barStreet);
        addLocation(alley);
        addLocation(policeStation);
        addLocation(bar);
        addLocation(warehouse);
        addLocation(rooftop);
        addLocation(basement);

        this.start = home;

        // Exits
        // home <-> the three streets: the apartment door is always locked
        home.addExit("avenue", new LockedExit(avenue, "house key"));
        avenue.addExit("home", new LockedExit(home, "house key"));

        home.addExit("bar street", new LockedExit(barStreet, "house key"));
        barStreet.addExit("home", new LockedExit(home, "house key"));

        home.addExit("alley", new LockedExit(alley, "house key"));
        alley.addExit("home", new LockedExit(home, "house key"));

        // avenue <-> police station
        avenue.addExit("police station", new OpenExit(policeStation));
        policeStation.addExit("avenue", new OpenExit(avenue));

        // bar street <-> bar
        barStreet.addExit("bar", new OpenExit(bar));
        bar.addExit("bar street", new OpenExit(barStreet));

        // alley -> warehouse: a door with a random code, given by the informant
        Random random = new Random();
        int number = 1000 + random.nextInt(9000);
        this.warehouseCode = String.valueOf(number);

        alley.addExit("warehouse", new CodeExit(warehouse, this.warehouseCode));
        warehouse.addExit("alley", new OpenExit(alley));

        // warehouse <-> rooftop: stairs
        warehouse.addExit("rooftop", new OpenExit(rooftop));
        rooftop.addExit("warehouse", new OpenExit(warehouse));

        // rooftop -> basement: one way, no way back
        rooftop.addExit("basement", new OpenExit(basement));

        // Items
        home.addItem(new Key("key", "The key of your apartment.", 1, "house key"));

        bar.addItem(new Potion("health potion",
                "A small red bottle. It restores your health.",
                2, Potion.PotionType.HEALTH, HEALTH_POTION_AMOUNT));

        policeStation.addItem(new Potion("mana potion",
                "A small blue bottle. It restores your magic.",
                2, Potion.PotionType.MANA, MANA_POTION_AMOUNT));

        policeStation.addItem(new Scroll("scroll",
                "An old scroll left by a colleague. It teaches a healing spell.",
                1, new HealingSpell()));

        // Characters (they add themselves to their location)
        new NPC("informant",
                "Psst... The warehouse door code is " + this.warehouseCode
                + ". You didn't hear it from me.",
                bar);

        new NPC("colleague",
                "The trafficker hides in the old warehouse at the end of the alley. "
                + "Take what you need here, and be careful.",
                policeStation);

        new NPC("sister",
                "Please, help me! Get me out of here!",
                basement);

        // Enemies
        Enemy guard = new Enemy("guard", GUARD_HEALTH, GUARD_DAMAGE, alley);
        guard.setSpell(new StunSpell());

        this.trafficker = new Wizard("trafficker",
                TRAFFICKER_HEALTH, TRAFFICKER_DAMAGE,
                TRAFFICKER_MANA, TRAFFICKER_MAGIC_DAMAGE, TRAFFICKER_SPELL_COST,
                basement);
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

    // Get the warehouse code (given by the informant)
    public String getWarehouseCode() {
        return this.warehouseCode;
    }

    // Get the trafficker (used to check the victory)
    public Wizard getTrafficker() {
        return this.trafficker;
    }
}