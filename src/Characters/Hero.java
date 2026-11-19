
package adventure.Characters;

import adventure.item.Backpack;
import adventure.spell.Spell;
import adventure.world.Location;

import java.util.ArrayList;
import java.util.List;

public class Hero extends GameCharacter {

    // Hero's mana points
    private int mana;

    // Hero's backpack
    private Backpack backpack;

    // Spells learned by the hero
    private List<Spell> learnedSpells;

    // Hero's current location
    private Location currentLocation;

    // Create the hero with 100 HP and 50 MP
    public Hero(String name, Location startingLocation) {
        super(name, 100);

        this.mana = 50;
        this.backpack = new Backpack(15);
        this.learnedSpells = new ArrayList<>();
        this.currentLocation = startingLocation;
    }

    // Get the hero's current mana
    public int getMana() {
        return mana;
    }

    // Get the hero's backpack
    public Backpack getBackpack() {
        return backpack;
    }

    // Get the hero's current location
    public Location getCurrentLocation() {
        return currentLocation;
    }

    // Move the hero to another location
    public void setCurrentLocation(Location location) {
        if (location != null) {
            this.currentLocation = location;
        }
    }

    // Use mana if there is enough available
    public boolean useMana(int amount) {
        if (amount < 0 || mana < amount) {
            return false;
        }

        mana -= amount;
        return true;
    }

    // Restore mana without going over 50
    public void restoreMana(int amount) {
        if (amount > 0) {
            mana = Math.min(50, mana + amount);
        }
    }

    // Learn a new spell
    public void learnSpell(Spell spell) {
        if (spell != null && !learnedSpells.contains(spell)) {
            learnedSpells.add(spell);
        }
    }

    // Get the spells the hero has learned
    public List<Spell> getLearnedSpells() {
        return List.copyOf(learnedSpells);
    }

    // Define how the hero interacts
    @Override
    public String interact() {
        return "The hero is ready to continue the mission.";
    }
}
