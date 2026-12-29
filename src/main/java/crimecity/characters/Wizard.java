package crimecity.characters;

import crimecity.world.Location;

public class Wizard extends Enemy {

    // Wizard's mana points
    private int mana;

    // Damage dealt by the magic attack
    private final int magicDamage;

    // Mana cost of one magic attack (constant, fixed at creation)
    private final int manaCost;

    // Wizard constructor
    public Wizard(String name, int health, int attackDamage,
                  int mana, int magicDamage, int manaCost,
                  Location startingLocation) {

        super(name, health, attackDamage, startingLocation);

        this.mana = Math.max(0, mana);
        this.magicDamage = Math.max(0, magicDamage);
        this.manaCost = Math.max(1, manaCost);
    }

    // Get the current mana points
    public int getMana() {
        return mana;
    }

    // Check whether the wizard can cast a magic attack
    public boolean canCastSpell() {
        return isAlive() && mana >= manaCost;
    }

    // Let the wizard cast a magic attack
    public boolean castSpell(GameCharacter target) {
        if (target == null || !target.isAlive() || !canCastSpell()) {
            return false;
        }

        mana -= manaCost;
        target.takeDamage(magicDamage);

        return true;
    }

    // A wizard uses magic while it has enough mana, then attacks normally
    @Override
    public void attack(GameCharacter target) {
        if (!castSpell(target)) {
            super.attack(target);
        }
    }

    // Restore mana points
    public void restoreMana(int amount) {
        if (amount > 0) {
            mana += amount;
        }
    }

    // Wizard-specific interaction
    @Override
    public String interact() {
        return getName() + " prepares a magical attack!";
    }
}
