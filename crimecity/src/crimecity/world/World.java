package crimecity.world;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class World {

    private final Map<String, Location> locations;

    // Location where the hero starts the game
    private Location start;

    public World() {
        locations = new HashMap<>();

        Location home = new Location("home",
                "Your apartment. The phone has just rung: your sister has been kidnapped.");
        addLocation(home);
        this.start = home;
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