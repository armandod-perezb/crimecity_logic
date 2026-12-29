package crimecity.command;

import crimecity.characters.GameCharacter;
import crimecity.characters.Hero;
import crimecity.game.Game;
import crimecity.spell.AttackSpell;
import crimecity.spell.HealingSpell;
import crimecity.spell.StunSpell;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

// ATTACK and CAST
public class FightCommandsTest {

    private Game game;
    private Hero hero;

    @Before
    public void setUp() {
        game = new Game();
        hero = game.getHero();
    }

    // Executes a command as if the player typed it
    private String run(String input) {
        return game.getCommandManager().execute(input, game);
    }

    // Puts the hero in a place and returns the enemy that is there
    private GameCharacter goToEnemy(String place, String enemy) {
        hero.setCurrentLocation(game.getWorld().getLocation(place));
        return hero.getCurrentLocation().findCharacter(enemy);
    }

    // 15 damage to the thug, 8 to the hero
    @Test
    public void basicAttackHurtsAndTheEnemyStrikesBack() {
        GameCharacter thug = goToEnemy("alley", "Thug");

        run("attack thug");

        assertEquals(15, thug.getHealth());
        assertEquals(92, hero.getHealth());
    }

    // The second attack kills the thug
    @Test
    public void defeatedEnemyDoesNotStrikeBack() {
        GameCharacter thug = goToEnemy("alley", "Thug");

        run("attack thug");
        String result = run("attack thug");

        assertFalse(thug.isAlive());
        assertTrue(result.contains("You defeated Thug"));
        assertEquals(92, hero.getHealth());
    }

    // The spell does 25 damage and costs 10 mana
    @Test
    public void attackWithASpellUsesMana() {
        GameCharacter thug = goToEnemy("alley", "Thug");
        hero.learnSpell(new AttackSpell());

        run("attack thug with attack");

        assertEquals(5, thug.getHealth());
        assertEquals(40, hero.getMana());
    }

    // The guard uses its Stun spell when attacked
    @Test
    public void guardStunsTheHero() {
        goToEnemy("warehouse", "Guard");

        run("attack guard");

        assertTrue(game.isStunned());
    }

    // Bad target, bad spell, or a spell reserved to enemies
    @Test
    public void invalidAttacksFail() {
        goToEnemy("alley", "Thug");
        hero.learnSpell(new StunSpell());

        String[] inputs = {"attack", "attack ghost", "attack thug with",
                "attack thug with fire", "attack thug with stun"};
        for (String input : inputs) {
            run(input);
            assertTrue(input, game.hasActionFailed());
        }
        assertEquals(100, hero.getHealth());
    }

    // 30 health points for 15 mana
    @Test
    public void castHealsTheHero() {
        hero.learnSpell(new HealingSpell());
        hero.takeDamage(50);

        run("cast healing");

        assertEquals(80, hero.getHealth());
        assertEquals(35, hero.getMana());
    }

    // No mana is spent on a refused spell
    @Test
    public void castRefusesUnknownAndOffensiveSpells() {
        hero.learnSpell(new AttackSpell());

        String[] inputs = {"cast", "cast healing", "cast attack"};
        for (String input : inputs) {
            run(input);
            assertTrue(input, game.hasActionFailed());
        }
        assertEquals(50, hero.getMana());
    }

    // 5 mana left is not enough for Healing
    @Test
    public void castFailsWithoutEnoughMana() {
        hero.learnSpell(new HealingSpell());
        hero.useMana(45);

        run("cast healing");

        assertTrue(game.hasActionFailed());
        assertEquals(5, hero.getMana());
    }
}