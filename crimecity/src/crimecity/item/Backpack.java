
package crimecity.item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Backpack extends Item {

    // The backpack can hold up to 5 items
    private static final int MAX_ITEMS = 5;

    // Maximum volume the backpack can carry
    private final int maxVolume;

    // Items currently stored in the backpack
    private final List<Item> items;

    // Create an empty backpack
    public Backpack(int maxVolume) {
        super("Backpack", "A bag used to carry items.", 1);

        if (maxVolume <= 0) {
            throw new IllegalArgumentException("Volume must be positive.");
        }

        this.maxVolume = maxVolume;
        this.items = new ArrayList<>();
    }

    // Calculate the volume used by the items
    public int getUsedVolume() {
        int total = 0;

        for (Item item : items) {
            total += item.getVolume();
        }

        return total;
    }

    // Check if an item can fit in the backpack
    public boolean canAddItem(Item item) {
        if (item == null || item instanceof Backpack) {
            return false;
        }

        return items.size() < MAX_ITEMS
                && item.getVolume() <= maxVolume - getUsedVolume();
    }

    // Add an item if there is enough space
    public boolean addItem(Item item) {
        if (!canAddItem(item)) {
            return false;
        }

        items.add(item);
        return true;
    }

    // Remove an item from the backpack
    public boolean removeItem(Item item) {
        return items.remove(item);
    }

    // Find an item by its name
    public Item findItem(String name) {
        if (name == null) {
            return null;
        }

        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }

        return null;
    }

    // Return the items stored in the backpack
    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    // Get the current number of items
    public int getItemCount() {
        return items.size();
    }

    // Get the maximum number of items
    public int getMaxItems() {
        return MAX_ITEMS;
    }

    // Get the maximum volume
    public int getMaxVolume() {
        return maxVolume;
    }

    // Check if the backpack is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }
}
