package adventure.entity;

public class NPC extends GameCharacter {

    private String dialogue;

    public NPC(String name, String dialogue) {
        super(name, 100);
        this.dialogue = dialogue;
    }

    @Override
    public String interact() {
        return dialogue;
    }
}