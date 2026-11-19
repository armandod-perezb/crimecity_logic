package adventure.entity;

public class Enemy extends GameCharacter {

    // Dégâts infligés par l'ennemi
    private int attackDamage;

    // Constructeur de l'ennemi
    public Enemy(String name, int health, int attackDamage) {
        super(name, health);
        this.attackDamage = Math.max(0, attackDamage);
    }

    // Retourne les dégâts de l'ennemi
    public int getAttackDamage() {
        return attackDamage;
    }

    // Permet à l'ennemi d'attaquer un personnage
    public void attack(GameCharacter target) {
        if (target != null && isAlive() && target.isAlive()) {
            target.takeDamage(attackDamage);
        }
    }

    // Interaction spécifique à un ennemi
    @Override
    public String interact() {
        return getName() + " blocks your way!";
    }
}