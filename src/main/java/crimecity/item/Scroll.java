
package crimecity.item;

import crimecity.spell.Spell;

public class Scroll extends Item {

    // The spell that can be learned from this scroll
    private final Spell spell;

    // Create a scroll containing a spell
    public Scroll(String name, String description, int volume, Spell spell) {
        super(name, description, volume);

        if (spell == null) {
            throw new IllegalArgumentException("A scroll must contain a spell.");
        }

        this.spell = spell;
    }

    // Get the spell stored in the scroll
    public Spell getSpell() {
        return spell;
    }
}
