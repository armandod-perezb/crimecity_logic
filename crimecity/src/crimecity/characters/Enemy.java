package crimecity.characters;

import crimecity.world.Location;

public class Enemy extends GameCharacter {

    // Damage dealt by the enemy
    private final int attackDamage;

    // Enemy constructor
    public Enemy(String name, int health, int attackDamage, Location startingLocation) {
        super(name, health, startingLocation);
        if (attackDamage < 0) {
            attackDamage = 0;
        }
        this.attackDamage = attackDamage;
    }

    // Get the enemy's damage
    public int getAttackDamage() {
        return attackDamage;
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