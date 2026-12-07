package crimecity.world.exit;

import crimecity.characters.Hero;
import crimecity.world.Location;

public class CodeExit extends Exit {

    // Code the player must enter to go through
    private final String secretCode;

    public CodeExit(Location target, String secretCode) {
        super(target);
        if(secretCode == null){
            throw new IllegalArgumentException("A code exit needs a secret code");
        }
        this.secretCode = secretCode;
    }

    // The input must match the secret code exactly
    @Override
    public boolean canUse(Hero hero, String input) {
        return secretCode.equals(input);
    }
}
