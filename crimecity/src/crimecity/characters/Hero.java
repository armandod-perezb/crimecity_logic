package crimecity.characters;

import crimecity.item.Backpack;
import crimecity.spell.Spell;
import crimecity.world.Location;

import java.util.ArrayList;
import java.util.List;

public class Hero extends GameCharacter {

    // Maximum mana of the hero
    private static final int MAX_MANA = 50;

    // Hero's mana points
    private int mana;

    // Location the hero came from (null at the start)
    private Location previousLocation;

    // Hero's backpack
    private Backpack backpack;

    // Spells learned by the hero
    private List<Spell> learnedSpells;

    // Create the hero with 100 HP and full mana
    public Hero(String name, Location startingLocation) {
        super(name, 100, startingLocation);

        this.mana = MAX_MANA;
        this.backpack = new Backpack(15);
        this.learnedSpells = new ArrayList<>();
    }

    // Get the hero's current mana
    public int getMana() {
        return mana;
    }

    // Get the hero's backpack
    public Backpack getBackpack() {
        return backpack;
    }

    // Use mana if there is enough available
    public boolean useMana(int amount) {
        if (amount < 0 || mana < amount) {
            return false;
        }

        mana -= amount;
        return true;
    }

    // Restore mana without going over the maximum
    public void restoreMana(int amount) {
        if (amount > 0) {
            mana = Math.min(MAX_MANA, mana + amount);
        }
    }

    // Learn a new spell
    public void learnSpell(Spell spell) {
        if (spell != null && !knowsSpell(spell.getName())) {
            learnedSpells.add(spell);
        }
    }

    // A learned spell found by its name, or null
    public Spell findSpell(String spellName) {
        for (Spell spell : learnedSpells) {
            if (spell.getName().equalsIgnoreCase(spellName)) {
                return spell;
            }
        }
        return null;
    }

    // Check by name if the hero already knows a spell
    public boolean knowsSpell(String spellName) {
        return findSpell(spellName) != null;
    }

    // Move the hero and remember where they came from
    @Override
    public void setCurrentLocation(Location location) {
        if (location != null && location != getCurrentLocation()) {
            previousLocation = getCurrentLocation();
        }
        super.setCurrentLocation(location);
    }

    public Location getPreviousLocation() {
        return previousLocation;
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
