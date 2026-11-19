
package adventure.item;

public class Potion extends Item {

    // The two types of potions
    public enum PotionType {
        HEALTH,
        MANA
    }

    private final PotionType type;
    private final int restoreAmount;

    // Create a potion with its type and healing amount
    public Potion(String name, String description, int volume,
                  PotionType type, int restoreAmount) {
        super(name, description, volume);
        this.type = type;
        this.restoreAmount = Math.max(0, restoreAmount);
    }

    // Get the potion type
    public PotionType getType() {
        return type;
    }

    // Get how many points the potion restores
    public int getRestoreAmount() {
        return restoreAmount;
    }
}
