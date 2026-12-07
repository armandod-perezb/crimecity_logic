
package crimecity.item;

public abstract class Item {

    // Basic item information
    private String name;
    private String description;
    private int volume;

    // Create an item with its name, description and volume
    public Item(String name, String description, int volume) {
        this.name = name;
        this.description = description;
        this.volume = Math.max(0, volume);
    }

    // Get the item's name
    public String getName() {
        return name;
    }

    // Get the item's description
    public String getDescription() {
        return description;
    }

    // Get the space this item takes in the backpack
    public int getVolume() {
        return volume;
    }

    // Show the item's information
    @Override
    public String toString() {
        return name + " - " + description
                + " (Volume: " + volume + ")";
    }
}
