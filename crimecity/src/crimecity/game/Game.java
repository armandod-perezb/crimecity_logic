package crimecity.game;

import crimecity.characters.Hero;
import crimecity.command.AttackCommand;
import crimecity.command.CommandManager;
import crimecity.command.GoCommand;
import crimecity.command.HelpCommand;
import crimecity.command.LookCommand;
import crimecity.command.QuitCommand;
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

    public Game() {
        this.world = new World();
        this.hero = new Hero("Agent", this.world.getStart());

        this.commandManager = new CommandManager();
        this.commandManager.register("GO", new GoCommand());
        this.commandManager.register("LOOK", new LookCommand());
        this.commandManager.register("TAKE", new TakeCommand());
        this.commandManager.register("USE", new UseCommand());
        this.commandManager.register("TALK", new TalkCommand());
        this.commandManager.register("ATTACK", new AttackCommand());
        this.commandManager.register("HELP", new HelpCommand());
        this.commandManager.register("QUIT", new QuitCommand());

        this.state = GameState.RUNNING;
        this.remainingTime = 360;
    }

    // Stops the game (used by QuitCommand)
    public void quit() {
        this.state = GameState.QUIT;
    }

    // Ends the game with a victory (called when the trafficker is defeated)
    public void win() {
        System.out.println();
        System.out.println("The trafficker falls to the ground. You untie your sister.");
        System.out.println("Together, you find a back door and run outside...");
        System.out.println("WEE-OOO WEE-OOO! Police cars and ambulances arrive, lights flashing.");
        System.out.println("Your colleagues arrest the trafficker. Your sister is safe.");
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

    // Makes time pass (in minutes)
    public void advanceTime(int minutes) {
        this.remainingTime = this.remainingTime - minutes;
        if (this.remainingTime < 0) {
            this.remainingTime = 0;
        }
    }

    // True when there is no time left
    public boolean isSunrise() {
        return this.remainingTime == 0;
    }

    // Main game loop: reads the player's commands until the game ends
    public void start() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("The phone rings in the middle of the night...");
        System.out.println("Your sister has been kidnapped. Find her before sunrise!");
        System.out.println(this.hero.getCurrentLocation().getFullDescription());

        while (this.state == GameState.RUNNING) {
            System.out.print("> ");
            String input = scanner.nextLine();

            String result = this.commandManager.execute(input, this);
            System.out.println(result);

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
        }
        if (isSunrise()) {
            System.out.println("The sun is rising... The sorcerer has left with your sister.");
            this.state = GameState.LOST;
        }
        if (this.state == GameState.RUNNING && !this.world.getTrafficker().isAlive()) {
            win();
        }
    }
}