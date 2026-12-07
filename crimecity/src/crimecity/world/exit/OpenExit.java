package crimecity.world.exit;

import crimecity.characters.Hero;
import crimecity.world.Location;

public class OpenExit extends Exit {

    public OpenExit(Location target) {
        super(target);
    }

    // An open exit can always be used
    @Override
    public boolean canUse(Hero hero, String input) {
        return true;
    }
}
