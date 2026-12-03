package crimecity.command;

import crimecity.characters.Enemy;
import crimecity.characters.GameCharacter;
import crimecity.characters.Hero;
import crimecity.characters.Wizard;
import crimecity.game.Game;
import crimecity.spell.AttackSpell;
import crimecity.spell.DetectSpell;
import crimecity.spell.HealingSpell;
import crimecity.spell.Spell;
import crimecity.spell.StunSpell;

public class AttackCommand implements Command {

    // Damage dealt by the hero with a basic attack
    private static final int HERO_DAMAGE = 15;


    // ATTACK <enemy> [WITH <spell>]
    @Override
    public String execute(Game game, String[] args) {

        int withPosition = findWith(args);
        String targetName = joinWords(args, 0, withPosition);

        if (targetName.isEmpty()) {
            return "Please specify who to attack: ATTACK <enemy> [WITH <spell>]";
        }

        Hero hero = game.getHero();
        Enemy enemy = findEnemy(hero, targetName);

        if (enemy == null) {
            return "There is no enemy called " + targetName + " to attack here.";
        }

        // No WITH in the command: basic attack
        if (withPosition == args.length) {
            return basicAttack(game, hero, enemy);
        }

        String spellName = joinWords(args, withPosition + 1, args.length);

        if (spellName.isEmpty()) {
            return "Please specify a spell after WITH.";
        }

        return spellAttack(game, hero, enemy, spellName);
    }

    @Override
    public String getDescription() {
        return "Attack an enemy: ATTACK <enemy> [WITH <spell>]";
    }

    @Override
    public int getTime() {
        return 5;
    }

   

    private String basicAttack(Game game, Hero hero, Enemy enemy) {
        enemy.takeDamage(HERO_DAMAGE);
        String message = "You attack " + enemy.getName() + " for " + HERO_DAMAGE + " damage.";
        return endTurn(game, hero, enemy, message);
    }

    // The hero must know the spell and have enough mana
    private String spellAttack(Game game, Hero hero, Enemy enemy, String spellName) {
        Spell spell = findSpell(hero, spellName);

        if (spell == null) {
            return "You don't know the spell " + spellName + ".";
        }
        // StunSpell always stuns the player, so only enemies can use it
        if (spell instanceof StunSpell) {
            return "Only your enemies can use " + spell.getName() + ".";
        }
        if (!hero.useMana(spell.getManaCost())) {
            return "You don't have enough mana.";
        }

        // Healing is cast on the hero, the other spells on the enemy
        GameCharacter target = enemy;
        if (spell instanceof HealingSpell) {
            target = hero;
        }

        String message = spell.cast(game, target);

        // Detect is not an attack, so the enemy does not strike back
        if (spell instanceof DetectSpell) {
            return message;
        }

        return endTurn(game, hero, enemy, message);
    }

    // After the hero's attack, the enemy is defeated or strikes back
    private String endTurn(Game game, Hero hero, Enemy enemy, String message) {
        if (!enemy.isAlive()) {
            return message + "\nYou defeated " + enemy.getName() + "!";
        }

        Spell spell = enemy.getSpell();

        if (spell instanceof AttackSpell) {
            // The text returned by cast is written for the hero, so it is not shown
            spell.cast(game, hero);
            // The enemy can use this spell only once
            enemy.setSpell(null);
            message = message + "\n" + enemy.getName() + " casts " + spell.getName() + " on you!";
        } else {
            if (spell instanceof StunSpell) {
                message = message + "\n" + spell.cast(game, hero);
            }
            counterAttack(enemy, hero);
            message = message + "\n" + enemy.getName() + " strikes back!";
        }

        return message + " Your health: " + hero.getHealth();
    }

    // A wizard uses magic while it has enough mana
    private void counterAttack(Enemy enemy, Hero hero) {
        if (enemy instanceof Wizard) {
            Wizard wizard = (Wizard) enemy;
            if (wizard.castSpell(hero)) {
                return;
            }
        }
        enemy.attack(hero);
    }


    // Position of the word WITH, or args.length if there is none
    private int findWith(String[] args) {
        for (int i = 0; i < args.length; i++) {
            if (args[i].equalsIgnoreCase("WITH")) {
                return i;
            }
        }
        return args.length;
    }

    // Join the words from position start up to (not including) position end
    private String joinWords(String[] args, int start, int end) {
        String text = "";
        for (int i = start; i < end; i++) {
            text = text + args[i] + " ";
        }
        return text.trim();
    }

    // A living enemy in the hero's location, or null
    private Enemy findEnemy(Hero hero, String name) {
        GameCharacter character = hero.getCurrentLocation().findCharacter(name);
        if (character instanceof Enemy && character.isAlive()) {
            return (Enemy) character;
        }
        return null;
    }

    // A spell learned by the hero, or null
    private Spell findSpell(Hero hero, String name) {
        for (Spell spell : hero.getLearnedSpells()) {
            if (spell.getName().equalsIgnoreCase(name)) {
                return spell;
            }
        }
        return null;
    }
}
