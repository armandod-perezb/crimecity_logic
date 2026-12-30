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
    public String win() {
        String message="\n";
        message+="The sorcerer falls to the ground. You untie your sister.\n";
        message+="You call your colleagues for backup.\n";
        message+="Together, you run down the tower and out of the warehouse...\n";
        message+="WEE-OOO WEE-OOO! Police cars and ambulances arrive, lights flashing.\n";
        message+="Your colleagues arrest the sorcerer. Your sister is safe.\n";
        message+="You rescued your sister before sunrise. Well done!";
        this.state = GameState.WON;
        return message;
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

    public GameState getState(){
        return this.state;
    }

    // Living enemies here hit the hero while they cannot fight back
    private String enemiesAttack() {
        String message = "";
        for (GameCharacter character : this.hero.getCurrentLocation().getCharacters()) {
            if (character instanceof Enemy && character.isAlive() && this.hero.isAlive()) {
                Enemy enemy = (Enemy) character;
                enemy.attack(this.hero);
                message += "\n" + enemy.getName() + " attacks you while you are stunned! Your health: "
                        + this.hero.getHealth();
            }
        }
        return message;
    }

    // Plays one stunned turn and gives ATTACK back after the last one
    private String updateStun() {
        String message = enemiesAttack();
        this.stunTurns = this.stunTurns - 1;
        if (this.stunTurns == 0) {
            this.commandManager.register("ATTACK", new AttackCommand());
            message += "\nYou are no longer stunned. You can attack again.";
        }
        return message;
    }

    // Intro of the game
    public String getIntro(){
        String message = "The phone rings in the middle of the night...\n";
        message+="Your sister has been kidnapped. Find her before sunrise!\n";
        message+=this.hero.getCurrentLocation().getFullDescription();
        return message;
    }

    public String processTurn(String input){
        if(this.state != GameState.RUNNING){
            return "Game is already over";
        }
 
        // Checked before the command, so the turn that stuns is not counted
        boolean wasStunned = isStunned();

        String result = this.commandManager.execute(input, this);

        // Empty lines do not count as a turn
        if (wasStunned && this.state == GameState.RUNNING && !input.trim().isEmpty()) {
            result += updateStun();
        }

        result+=checkGameState();

        return result;
        
    }

    // Checks after each command if the game is won or lost
    private String checkGameState() {
        String message="";
        // A game already over by QUIT cannot be won or lost
        if (this.state == GameState.RUNNING) {
            if (!this.hero.isAlive()) {
                message += "\nYou have no health left...";
                this.state = GameState.LOST;
            } else if (this.world.isSisterRescued(this.hero)) {
                message += win();
            } else if (isSunrise()) {
                message += "\nThe sun is rising... The sorcerer has left with your sister.";
                this.state = GameState.LOST;
            }
        }
        if (this.state != GameState.RUNNING) {
            message += "\nGame is ended";
        }
        return message;
    }
}