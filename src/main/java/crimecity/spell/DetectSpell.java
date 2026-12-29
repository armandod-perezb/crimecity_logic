package crimecity.spell;

import crimecity.characters.Enemy;
import crimecity.characters.GameCharacter;
import crimecity.characters.Hero;
import crimecity.game.Game;
import crimecity.item.Item;
import crimecity.world.Location;
import crimecity.world.exit.Exit;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DetectSpell extends Spell {

    private static final int MANA_COST = 5;

    public DetectSpell() {
        super("Detect", MANA_COST);
    }

    // Senses who is here, reveals hidden items and warns about nearby enemies
    @Override
    public String cast(Game game, GameCharacter target) {
        Hero hero = game.getHero();
        Location place = hero.getCurrentLocation();

        return senseCharacters(hero, place) + "\n"
                + revealItems(place) + "\n"
                + senseNearbyEnemies(place);
    }

    // Living characters in the hero's location
    private String senseCharacters(Hero hero, Location place) {
        List<String> names = new ArrayList<>();
        for (GameCharacter character : place.getCharacters()) {
            if (character != hero && character.isAlive()) {
                names.add(character.getName());
            }
        }

        if (names.isEmpty()) {
            return "You sense no one around you.";
        }
        return "You sense the presence of: " + String.join(", ", names);
    }

    // Hidden items become visible and can then be examined or taken
    private String revealItems(Location place) {
        List<String> names = new ArrayList<>();
        for (Item item : place.revealHiddenItems()) {
            names.add(item.getName());
        }

        if (names.isEmpty()) {
            return "You find nothing hidden here.";
        }
        return "You discover something hidden: " + String.join(", ", names);
    }

    // Living enemies behind each exit of the hero's location
    private String senseNearbyEnemies(Location place) {
        String text = "";
        for (Map.Entry<String, Exit> exit : place.getExits().entrySet()) {
            for (GameCharacter character : exit.getValue().getTarget().getCharacters()) {
                if (character instanceof Enemy && character.isAlive()) {
                    text = text + "\nDanger towards " + exit.getKey() + ": " + character.getName();
                }
            }
        }

        if (text.isEmpty()) {
            return "You sense no enemies nearby.";
        }
        return "Nearby enemies:" + text;
    }
}
