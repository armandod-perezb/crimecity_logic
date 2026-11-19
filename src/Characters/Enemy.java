package adventure.entity;

public class Wizard extends Enemy {

    // Points de mana du sorcier
    private int mana;

    // Dégâts de l'attaque magique
    private int magicDamage;

    // Coût en mana d'une attaque magique
    private int manaCost;

    // Constructeur du sorcier
    public Wizard(String name, int health, int attackDamage,
                  int mana, int magicDamage, int manaCost) {

        super(name, health, attackDamage);

        this.mana = Math.max(0, mana);
        this.magicDamage = Math.max(0, magicDamage);
        this.manaCost = Math.max(1, manaCost);
    }

    // Retourne les points de mana actuels
    public int getMana() {
        return mana;
    }

    // Vérifie si le sorcier peut lancer une attaque magique
    public boolean canCastSpell() {
        return isAlive() && mana >= manaCost;
    }

    // Permet au sorcier de lancer une attaque magique
    public boolean castSpell(GameCharacter target) {
        if (target == null || !target.isAlive() || !canCastSpell()) {
            return false;
        }

        mana -= manaCost;
        target.takeDamage(magicDamage);

        return true;
    }

    // Restaure les points de mana
    public void restoreMana(int amount) {
        if (amount > 0) {
            mana += amount;
        }
    }

    // Interaction spécifique au sorcier
    @Override
    public String interact() {
        return getName() + " prepares a magical attack!";
    }
}