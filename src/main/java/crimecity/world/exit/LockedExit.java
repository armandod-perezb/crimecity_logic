package crimecity.world.exit;

import crimecity.characters.Hero;
import crimecity.item.Item;
import crimecity.item.Key;
import crimecity.world.Location;

public class LockedExit extends Exit {

    // Identifier of the key that opens this exit
    private final String requiredKeyId;

    public LockedExit(Location target, String requiredKeyId) {
        super(target);
        if(requiredKeyId == null){
            throw new IllegalArgumentException("A locked exit needs a key id");
        }
        this.requiredKeyId = requiredKeyId;
    }

    // The hero needs the matching key in the backpack
    @Override
    public boolean canUse(Hero hero, String input) {
        if (hero == null) {
            return false;
        }
        for (Item item : hero.getBackpack().getItems()) {
            if (item instanceof Key key && key.matches(requiredKeyId)) {
                return true;
            }
        }
        return false;
    }
}
