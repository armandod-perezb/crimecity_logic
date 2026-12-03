package crimecity.characters;

import crimecity.spell.Spell;
import crimecity.world.Location;

public class Enemy extends GameCharacter {

    // Damage dealt by the enemy
    private final int attackDamage;

    // Spell the enemy can cast (null if it has none)
    private Spell spell;

    // Enemy constructor
    public Enemy(String name, int health, int attackDamage, Location startingLocation) {
        super(name, health, startingLocation);
        if (attackDamage < 0) {
            attackDamage = 0;
        }
        this.attackDamage = attackDamage;
        this.spell = null;
    }

    // Get the enemy's damage
    public int getAttackDamage() {
        return attackDamage;
    }

    // Give a spell to the enemy
    public void setSpell(Spell spell) {
        this.spell = spell;
    }

    // Get the enemy's spell (null if it has none)
    public Spell getSpell() {
        return spell;
    }

    // Let the enemy attack a character
    public void attack(GameCharacter target) {
        if (target != null && isAlive() && target.isAlive()) {
            target.takeDamage(attackDamage);
        }
    }

    // Enemy-specific interaction
    @Override
    public String interact() {
        return getName() + " blocks your way!";
    }
}