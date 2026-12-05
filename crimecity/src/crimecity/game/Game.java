package crimecity.game;

import crimecity.characters.Enemy;
import crimecity.characters.GameCharacter;
import crimecity.characters.Hero;
import crimecity.command.AttackCommand;
import crimecity.command.CastCommand;
import crimecity.command.CommandManager;
import crimecity.command.DropCommand;
import crimecity.command.GoCommand;
import crimecity.command.HelpCommand;
import crimecity.command.LookCommand;
import crimecity.command.QuitCommand;
import crimecity.command.StatusCommand;
import crimecity.command.TakeCommand;
import crimecity.command.TalkCommand;
import crimecity.command.UseCommand;
import crimecity.world.World;

import java.util.Scanner;

public class Game {

    private World world;
    private Hero hero;
    private CommandManager commandManager;
    private GameState state;
    private int remainingTime;

    // Number of commands during which a stunned hero cannot attack
    private static final int STUN_DURATION = 2;

    // Commands left before the hero can attack again (0 if not stunned)
    private int stunTurns;

    // True if the last command could not do its action (it then takes no time)
    private boolean actionFailed;

    public Game() {
        this.world = new World();
        this.hero = new Hero("Agent", this.world.getStart());

        this.commandManager = new CommandManager();
        this.commandManager.register("TAKE", new TakeCommand());
        this.commandManager.register("USE", new UseCommand());
        this.commandManager.register("ATTACK", new AttackCommand());
        this.commandManager.register("QUIT", new QuitCommand());
        this.commandManager.register("GO", new GoCommand());
        this.commandManager.register("HELP", new HelpCommand());
        this.commandManager.register("LOOK", new LookCommand());
        this.commandManager.register("CAST", new CastCommand());
        this.commandManager.register("DROP", new DropCommand());
        this.commandManager.register("STATUS", new StatusCommand());
        this.commandManager.register("TALK", new TalkCommand());

        this.state = GameState.RUNNING;
        this.remainingTime = 360;
    }

    // Stops the game (used by QuitCommand)
    public void quit() {
        this.state = GameState.QUIT;
    }

    // Ends the game with a victory (called when the sister is rescued)
    public void win() {
        System.out.println();
        System.out.println("The sorcerer falls to the ground. You untie your sister.");
        System.out.println("You call your colleagues for backup.");
        System.out.println("Together, you run down the tower and out of the warehouse...");
        System.out.println("WEE-OOO WEE-OOO! Police cars and ambulances arrive, lights flashing.");
        System.out.println("Your colleagues arrest the sorcerer. Your sister is safe.");
        System.out.println("You rescued your sister before sunrise. Well done!");
        this.state = GameState.WON;
    }

    public Hero getHero() {
        return this.hero;
    }

    public World getWorld() {
        return this.world;
    }

    public CommandManager getCommandManager() {
        return this.commandManager;
    }

    // Time left before sunrise (in minutes)
    public int getRemainingTime() {
        return this.remainingTime;
    }

    // Makes time pass (in minutes)
    public void advanceTime(int minutes) {
        this.remainingTime = this.remainingTime - minutes;
        if (this.remainingTime < 0) {
            this.remainingTime = 0;
        }
    }

    // Marks the current command as failed and returns its message
    public String fail(String message) {
        this.actionFailed = true;
        return message;
    }

    public void clearFailure() {
        this.actionFailed = false;
    }

    public boolean hasActionFailed() {
        return this.actionFailed;
    }

    // True when there is no time left
    public boolean isSunrise() {
        return this.remainingTime == 0;
    }

    // Removes the ATTACK command for a few turns (used by StunSpell)
    public void stunHero() {
        this.commandManager.unregister("ATTACK");
        this.stunTurns = STUN_DURATION;
    }

    public boolean isStunned() {
        return this.stunTurns > 0;
    }

    // Living enemies here hit the hero while they cannot fight back
    private void enemiesAttack() {
        for (GameCharacter character : this.hero.getCurrentLocation().getCharacters()) {
            if (character instanceof Enemy && character.isAlive() && this.hero.isAlive()) {
                Enemy enemy = (Enemy) character;
                enemy.attack(this.hero);
                System.out.println(enemy.getName() + " attacks you while you are stunned! Your health: "
                        + this.hero.getHealth());
            }
        }
    }

    // Plays one stunned turn and gives ATTACK back after the last one
    private void updateStun() {
        enemiesAttack();
        this.stunTurns = this.stunTurns - 1;
        if (this.stunTurns == 0) {
            this.commandManager.register("ATTACK", new AttackCommand());
            System.out.println("You are no longer stunned. You can attack again.");
        }
    }

    // Main game loop: reads the player's commands until the game ends
    public void start() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("The phone rings in the middle of the night...");
        System.out.println("Your sister has been kidnapped. Find her before sunrise!");
        System.out.println(this.hero.getCurrentLocation().getFullDescription());

        while (this.state == GameState.RUNNING) {
            System.out.print("> ");
            // The input can be closed (Ctrl+Z or Ctrl+D): we quit the game
            if (!scanner.hasNextLine()) {
                quit();
                break;
            }
            String input = scanner.nextLine();

            // Checked before the command, so the turn that stuns is not counted
            boolean wasStunned = isStunned();

            String result = this.commandManager.execute(input, this);
            System.out.println(result);

            // Empty lines do not count as a turn
            if (wasStunned && this.state == GameState.RUNNING && !input.trim().isEmpty()) {
                updateStun();
            }

            checkGameState();
        }

        System.out.println("End of the game.");
        scanner.close();
    }

    // Checks after each command if the game is won or lost
    private void checkGameState() {
        if (this.state != GameState.RUNNING) {
            return;
        }
        if (!this.hero.isAlive()) {
            System.out.println("You have no health left...");
            this.state = GameState.LOST;
        } else if (this.world.isSisterRescued(this.hero)) {
            win();
        } else if (isSunrise()) {
            System.out.println("The sun is rising... The sorcerer has left with your sister.");
            this.state = GameState.LOST;
        }
    }
}