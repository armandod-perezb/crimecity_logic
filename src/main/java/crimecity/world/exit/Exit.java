package crimecity.world.exit;

import crimecity.characters.Hero;
import crimecity.world.Location;

public abstract class Exit {

    // Location this exit leads to (never null)
    private final Location target;

    public Exit(Location target) {
        if(target == null){ //target must not be null
            throw new IllegalArgumentException("An exit must lead to a location");
        }
        this.target = target;
    }

    // Get the location this exit leads to
    public Location getTarget() {
        return target;
    }

    // Check if the hero can go through; input is whatever the player typed (may be null)
    public abstract boolean canUse(Hero hero, String input);
}
