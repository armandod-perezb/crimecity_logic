package crimecity.characters;

import crimecity.world.Location;

import java.util.Objects;

public abstract class GameCharacter {

    private final String name;
    private final int maxHealth;
    private int health;

    // Location where the character currently is (never null)
    private Location currentLocation;

    public GameCharacter(String name, int health, Location startingLocation) {
        this.name = name;
        this.maxHealth = health;
        this.health = health;
        this.currentLocation = Objects.requireNonNull(startingLocation,
                "A character must start in a location");
        this.currentLocation.addCharacter(this);
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) {
            health = 0;
        }
    }

    // Get the character's current location
    public Location getCurrentLocation() {
        return currentLocation;
    }

    // Move the character to another location, keeping both locations' lists in sync
    public void setCurrentLocation(Location location) {
        if (location == null || location == currentLocation) {
            return;
        }

        currentLocation.removeCharacter(this);
        currentLocation = location;
        currentLocation.addCharacter(this);
    }

    public abstract String interact();

    // Give back health points, without going over the maximum
    public void restoreHealth(int amount) {
        health = health + amount;
        if (health > maxHealth) {
            health = maxHealth;
        }
    }
}
