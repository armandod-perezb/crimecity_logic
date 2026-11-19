package adventure.item;

public class Key extends Item {

    // Identifies which door the key can open
    private String keyId;

    // Create a key with its information
    public Key(String name, String description, int volume, String keyId) {
        super(name, description, volume);
        this.keyId = keyId;
    }

    // Get the key identifier
    public String getKeyId() {
        return keyId;
    }

    // Check if this key matches a door
    public boolean matches(String requiredKeyId) {
        return keyId != null && keyId.equals(requiredKeyId);
    }
}
