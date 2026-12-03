package crimecity.command;

import crimecity.characters.Enemy;
import crimecity.characters.Hero;
import crimecity.characters.Wizard;
import crimecity.game.Game;

public class AttackCommand implements Command {

    // Damage dealt by the hero with a basic attack
    private static final int HERO_DAMAGE = 15;

    // Attack an enemy in the current location
    @Override
    public String execute(Game game, String[] args) {

        if (args.length == 0) {
            return "Please specify who to attack.";
        }

        Hero hero = game.getHero();
        String targetName = String.join(" ", args);

        // Only a living enemy can be attacked
        if (!(hero.getCurrentLocation().findCharacter(targetName) instanceof Enemy enemy)
                || !enemy.isAlive()) {
            return "There is no enemy called " + targetName + " to attack here.";
        }

        enemy.takeDamage(HERO_DAMAGE);
        String result = "You attack " + enemy.getName() + " for " + HERO_DAMAGE + " damage.\n";

        if (!enemy.isAlive()) {
            return result + "You defeated " + enemy.getName() + "!";
        }

        // The enemy strikes back: a wizard uses magic while it has enough mana
        if (!(enemy instanceof Wizard wizard && wizard.castSpell(hero))) {
            enemy.attack(hero);
        }

        return result + enemy.getName() + " strikes back! Your health: " + hero.getHealth();
    }

    @Override
    public String getDescription() {
        return "Attack an enemy: ATTACK <name>";
    }

    @Override
    public int getTime() {
        return 5;
    }
}
