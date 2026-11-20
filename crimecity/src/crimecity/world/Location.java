package crimecity.world;

import crimecity.characters.GameCharacter;
import crimecity.world.exit.Exit;
import crimecity.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class Location {

    // Name of the location
    private final String name;

    // Characters currently present in this location.
    // Kept in sync by GameCharacter: do not call addCharacter/removeCharacter
    // directly, use GameCharacter.setCurrentLocation instead.
    private final List<GameCharacter> characters;
    private String description;
    private Map<String, Exit> exits;
    private List<Item> items;

    public Location(String name) {
        this.name = name;
        this.characters = new ArrayList<>();
    }

    // Get the name of the location
    public String getName() {
        return name;
    }

    // Get a read-only copy of the characters present here
    public List<GameCharacter> getCharacters() {
        return List.copyOf(characters);
    }

    // Register a character in this location (called by GameCharacter only)
    public void addCharacter(GameCharacter character) {
        if (character != null && !characters.contains(character)) {
            characters.add(character);
        }
    }

    // Unregister a character from this location (called by GameCharacter only)
    public void removeCharacter(GameCharacter character) {
        characters.remove(character);
    }
}
