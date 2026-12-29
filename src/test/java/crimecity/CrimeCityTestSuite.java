package crimecity;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

// Runs all the tests of the game at once
@RunWith(Suite.class)
@Suite.SuiteClasses({
    crimecity.characters.GameCharacterTest.class,
    crimecity.characters.HeroTest.class,
    crimecity.characters.EnemyTest.class,
    crimecity.item.BackpackTest.class,
    crimecity.spell.SpellTest.class,
    crimecity.world.exit.ExitTest.class,
    crimecity.command.CommandManagerTest.class,
    crimecity.command.GoCommandTest.class,
    crimecity.command.ItemCommandsTest.class,
    crimecity.command.FightCommandsTest.class,
    crimecity.game.ScenarioTest.class
})
public class CrimeCityTestSuite {

}
