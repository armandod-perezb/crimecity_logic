package crimecity.command;

import crimecity.characters.GameCharacter;
import crimecity.characters.Hero;
import crimecity.game.Game;
import crimecity.spell.AttackSpell;
import crimecity.spell.HealingSpell;
import crimecity.spell.StunSpell;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// ATTACK and CAST
class FightCommandsTest {

    private Game game;
    private Hero hero;

    @BeforeEach
    void setUp() {
        game = new Game();
        hero = game.getHero();
    }

    private String run(String input) {
        return game.getCommandManager().execute(input, game);
    }

    private GameCharacter goToEnemy(String place, String enemy) {
        hero.setCurrentLocation(game.getWorld().getLocation(place));
        return hero.getCurrentLocation().findCharacter(enemy);
    }

    // 15 damage to the thug, 8 to the hero
    @Test
    void basicAttackHurtsAndTheEnemyStrikesBack() {
        GameCharacter thug = goToEnemy("alley", "Thug");

        run("attack thug");

        assertEquals(15, thug.getHealth());
        assertEquals(92, hero.getHealth());
    }

    // The second attack kills the thug
    @Test
    void defeatedEnemyDoesNotStrikeBack() {
        GameCharacter thug = goToEnemy("alley", "Thug");

        run("attack thug");
        String result = run("attack thug");

        assertFalse(thug.isAlive());
        assertTrue(result.contains("You defeated Thug"));
        assertEquals(92, hero.getHealth());
    }

    // The spell does 25 damage and costs 10 mana
    @Test
    void attackWithASpellUsesMana() {
        GameCharacter thug = goToEnemy("alley", "Thug");
        hero.learnSpell(new AttackSpell());

        run("attack thug with attack");

        assertEquals(5, thug.getHealth());
        assertEquals(40, hero.getMana());
    }

    // The guard uses its Stun spell when attacked
    @Test
    void guardStunsTheHero() {
        goToEnemy("warehouse", "Guard");

        run("attack guard");

        assertTrue(game.isStunned());
    }

    // Bad target, bad spell, or a spell reserved to enemies
    @Test
    void invalidAttacksFail() {
        goToEnemy("alley", "Thug");
        hero.learnSpell(new StunSpell());

        String[] inputs = {"attack", "attack ghost", "attack thug with",
                "attack thug with fire", "attack thug with stun"};
        for (String input : inputs) {
            run(input);
            assertTrue(game.hasActionFailed(), input);
        }
        assertEquals(100, hero.getHealth());
    }

    // 30 health points for 15 mana
    @Test
    void castHealsTheHero() {
        hero.learnSpell(new HealingSpell());
        hero.takeDamage(50);

        run("cast healing");

        assertEquals(80, hero.getHealth());
        assertEquals(35, hero.getMana());
    }

    // No mana is spent on a refused spell
    @Test
    void castRefusesUnknownAndOffensiveSpells() {
        hero.learnSpell(new AttackSpell());

        for (String input : new String[] {"cast", "cast healing", "cast attack"}) {
            run(input);
            assertTrue(game.hasActionFailed(), input);
        }
        assertEquals(50, hero.getMana());
    }

    // 5 mana left is not enough for Healing
    @Test
    void castFailsWithoutEnoughMana() {
        hero.learnSpell(new HealingSpell());
        hero.useMana(45);

        run("cast healing");

        assertTrue(game.hasActionFailed());
        assertEquals(5, hero.getMana());
    }
}
