package crimecity.world;

import crimecity.characters.Enemy;
import crimecity.characters.GameCharacter;
import crimecity.characters.Hero;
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

    // Exits indexed by direction/name (e.g. "bar", "north")
    private final Map<String, Exit> exits;

    // Items lying on the floor of this location
    private final List<Item> items;

    // Items that cannot be seen or taken until they are revealed
    private final List<Item> hiddenItems;

    public Location(String name) {
        this(name, "");
    }

    public Location(String name, String description) {
        this.name = name;
        this.description = description == null ? "" : description;
        this.exits = new HashMap<>();
        this.items = new ArrayList<>();
        this.hiddenItems = new ArrayList<>();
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description == null ? "" : description;
    }

    // ---------- Exits ----------

    public void addExit(String direction, Exit exit) {
        if (direction != null && exit != null) {
            exits.put(direction.toLowerCase(), exit);
        }
    }

    // Returns the exit for that direction, or null if there is none
    public Exit getExit(String direction) {
        if (direction == null) {
            return null;
        }
        return exits.get(direction.toLowerCase());
    }

    // Read-only view of all exits
    public Map<String, Exit> getExits() {
        return Map.copyOf(exits);
    }

    // ---------- Items ----------

    public void addItem(Item item) {
        if (item != null && !items.contains(item)) {
            items.add(item);
        }
    }

    public boolean removeItem(Item item) {
        return items.remove(item);
    }

    // Read-only copy of the items on the floor
    public List<Item> getItems() {
        return List.copyOf(items);
    }

    // Finds an item by name (case-insensitive), or null
    public Item findItem(String itemName) {
        if (itemName == null) {
            return null;
        }
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                return item;
            }
        }
        return null;
    }

    // ---------- Hidden items ----------

    public void addHiddenItem(Item item) {
        if (item != null && !hiddenItems.contains(item)) {
            hiddenItems.add(item);
        }
    }

    // Puts the hidden items on the floor and returns them (used by DetectSpell)
    public List<Item> revealHiddenItems() {
        List<Item> revealed = List.copyOf(hiddenItems);
        for (Item item : revealed) {
            addItem(item);
        }
        hiddenItems.clear();
        return revealed;
    }

    // ---------- Characters ----------

    // Finds a character by name (case-insensitive), or null
    public GameCharacter findCharacter(String characterName) {
        if (characterName == null) {
            return null;
        }
        for (GameCharacter character : characters) {
            if (character.getName().equalsIgnoreCase(characterName)) {
                return character;
            }
        }
        return null;
    }

    // True if at least one enemy here is still alive
    public boolean hasLivingEnemy() {
        for (GameCharacter character : characters) {
            if (character instanceof Enemy && character.isAlive()) {
                return true;
            }
        }
        return false;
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

    // Full text shown by the LOOK command
    public String getFullDescription() {
        String text = "== " + name + " ==\n";
        if (!description.isEmpty()) {
            text = text + description + "\n";
        }

        if (!items.isEmpty()) {
            List<String> itemNames = new ArrayList<>();
            for (Item item : items) {
                itemNames.add(item.getName());
            }
            text = text + "Items: " + String.join(", ", itemNames) + "\n";
        }

        // The hero is not listed: the player does not need to see themselves
        List<String> names = new ArrayList<>();
        for (GameCharacter character : characters) {
            if (!(character instanceof Hero) && character.isAlive()) {
                names.add(character.getName());
            }
        }
        if (!names.isEmpty()) {
            text = text + "Characters: " + String.join(", ", names) + "\n";
        }

        if (!exits.isEmpty()) {
            text = text + "Exits: " + String.join(", ", exits.keySet()) + "\n";
        }
        return text;
    }

    @Override
    public String toString() {
        return name;
    }
}
