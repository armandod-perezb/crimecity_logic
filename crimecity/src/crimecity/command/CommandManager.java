package crimecity.command;

import crimecity.game.Game;

import java.util.HashMap;
import java.util.Map;

public class CommandManager {

    private Map<String, Command> commands;

    public CommandManager() {
        commands = new HashMap<>();
    }

    // Add a command to the notebook
    public void register(String name, Command command) {
        commands.put(name.toUpperCase(), command);
    }

    // Remove a command from the notebook
    public void unregister(String name) {
        commands.remove(name.toUpperCase());
    }

    // Is this command in the notebook?
    public boolean has(String name) {
        Command command = commands.get(name.toUpperCase());
        if (command == null) {
            return false;
        }
        return true;
    }

    // Used by HELP
    public String getCommandNames() {
        String s = "";
        for (String name : commands.keySet()) {
            s = s + name + "\n";
        }
        return s;
    }

    public String execute(String input, Game game) {
        input = input.trim();
        if (input.equals("")) {
            return "";
        }

        String[] words = input.split(" +");
        String name = words[0].toUpperCase();

        String[] args = new String[words.length - 1];
        for (int i = 1; i < words.length; i++) {
            args[i - 1] = words[i];
        }

        Command command = commands.get(name);
        if (command == null) {
            return "Unknown command. Type HELP to see the commands.";
        }
        game.advanceTime(command.getTime());
        return command.execute(game, args);
    }




}