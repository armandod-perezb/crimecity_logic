package crimecity.spell;

import crimecity.characters.GameCharacter;
import crimecity.characters.Hero;
import crimecity.game.Game;
import crimecity.world.Location;

import java.util.List;

public class DetectSpell extends Spell {

    private static final int MANA_COST = 5;

    public DetectSpell() {
        super("Detect", MANA_COST);
    }

    @Override
    public String cast(Game game, GameCharacter target) {
        Hero hero = game.getHero();
        Location place = hero.getCurrentLocation();
        List<GameCharacter> characters = place.getCharacters();

        String s = "You sense the presence of: ";
        boolean found = false;

        for (GameCharacter character : characters) {
            if (character != hero && character.isAlive()) {
                s = s + character.getName() + " ";
                found = true;
            }
        }

        if (!found) {
            return "You sense no one around you.";
        }
        return s;
    }
}