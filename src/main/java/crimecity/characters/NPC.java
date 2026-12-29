package crimecity.characters;

import crimecity.world.Location;

public class NPC extends GameCharacter {

    private final String dialogue;

    public NPC(String name, String dialogue, Location startingLocation) {
        super(name, 100, startingLocation);
        this.dialogue = dialogue;
    }

    @Override
    public String interact() {
        return dialogue;
    }
}